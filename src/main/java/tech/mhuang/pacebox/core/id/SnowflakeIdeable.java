package tech.mhuang.pacebox.core.id;

import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.timer.SystemClock;
import tech.mhuang.pacebox.core.util.StringUtil;

import java.lang.management.ManagementFactory;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/**
 * id生成工具类.
 * <p>名称：IdWorker.java</p>
 * <p>描述：分布式自增长ID</p>
 * <pre>
 *     Twitter的 Snowflake　JAVA实现方案
 * </pre>
 * 核心代码为其IdWorker这个类实现，其原理结构如下，我分别用一个0表示一位，用—分割开部分的作用：
 * 1||0---0000000000 0000000000 0000000000 0000000000 0 --- 00000 ---00000 ---000000000000
 * 在上面的字符串中，第一位为未使用（实际上也可作为long的符号位），接下来的41位为毫秒级时间，
 * 然后5位datacenter标识位，5位机器ID（并不算标识符，实际是为线程标识），
 * 然后12位该毫秒内的当前毫秒内的计数， ，为一个Long型。
 * 这样的好处是，整体上按照时间自增排序，并且整个分布式系统内不会产生ID碰撞（由datacenter和机器ID作区分），
 * 并且效率较高，经测试，snowflake每秒能够产生26万ID左右，完全满足需要。
 * <p>
 * 64位ID (42(毫秒)+5(机器ID)+5(业务编码)+12(重复累加))
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SnowflakeIdeable implements BaseIdeable<String> {

    /**
     * 机器标识位数
     */
    private final long workerIdBits = 5L;
    /**
     * 数据中心标识位数
     */
    private final long datacenterIdBits = 5L;
    /**
     * 机器ID最大值
     */
    private final long maxWorkerId = ~(-1L << workerIdBits);
    /**
     * 数据中心ID最大值
     */
    private final long maxDatacenterId = ~(-1L << datacenterIdBits);

    /**
     * 上次生产id时间戳
     */
    private long lastTimestamp = -1L;
    /**
     * 0，并发控制
     */
    private long sequence = 0L;

    /**
     * 工作id
     */
    private final long workerId;
    /**
     * 数据标识id部分
     */
    private final long datacenterId;

    public SnowflakeIdeable() {
        this.datacenterId = getDatacenterId(maxDatacenterId);
        this.workerId = getMaxWorkerId(datacenterId, maxWorkerId);
    }

    /**
     * 初始化雪花算法
     *
     * @param workerId     工作机器ID
     * @param datacenterId 序列号
     */
    public SnowflakeIdeable(long workerId, long datacenterId) {
        if (workerId > maxWorkerId || workerId < 0) {
            throw new IllegalArgumentException(String.format("worker Id can't be greater than %d or less than 0", maxWorkerId));
        }
        if (datacenterId > maxDatacenterId || datacenterId < 0) {
            throw new IllegalArgumentException(String.format("datacenter Id can't be greater than %d or less than 0", maxDatacenterId));
        }
        this.workerId = workerId;
        this.datacenterId = datacenterId;
    }

    /**
     * 获取下一个ID
     *
     * @return 返回下一个ID
     */
    public synchronized long nextId() {
        long timestamp = timeGen();
        if (timestamp < lastTimestamp) {
            timestamp = lastTimestamp + 1;
//            throw new RuntimeException(String.format("Clock moved backwards.  Refusing to generate id for %d milliseconds", lastTimestamp - timestamp));
        }

        /**
         * 毫秒内自增位
         */
        long sequenceBits = 12L;
        if (lastTimestamp == timestamp) {
            // 当前毫秒内，则+1
            long sequenceMask = ~(-1L << sequenceBits);
            sequence = (sequence + 1) & sequenceMask;
            if (sequence == 0) {
                // 当前毫秒内计数满了，则等待下一秒
                timestamp = tilNextMillis(lastTimestamp);
            }
        } else {
            sequence = 0L;
        }
        lastTimestamp = timestamp;

        //时间毫秒左移22位
        long timestampLeftShift = sequenceBits + workerIdBits + datacenterIdBits;

        //数据中心ID左移17位
        long datacenterIdShift = sequenceBits + workerIdBits;

        //机器ID偏左移12位
        //时间起始标记点，作为基准，一般取系统的最近时间（一旦确定不能变动）
        long twepoch = 1288834974657L;
        return ((timestamp - twepoch) << timestampLeftShift)
                | (datacenterId << datacenterIdShift)
                | (workerId << sequenceBits) | sequence;
    }

    private long tilNextMillis(final long lastTimestamp) {
        long timestamp = this.timeGen();
        int count = 0;
        while (timestamp <= lastTimestamp) {
            if(count > 5){
                try {
                    Thread.sleep(1);
                    timestamp = System.currentTimeMillis();
                } catch (InterruptedException _) {

                }

            }else{
                timestamp = this.timeGen();
            }
            count = count + 1;
        }
        return timestamp;
    }

    private long timeGen() {
        return SystemClock.now();
    }


    /**
     * 获取 maxWorkerId
     *
     * @param datacenterId 数据中心ID
     * @param maxWorkerId  最大任务Id
     * @return 返回16位
     */
    protected long getMaxWorkerId(long datacenterId, long maxWorkerId) {
        StringBuilder mpid = new StringBuilder();
        mpid.append(datacenterId);
        String name = ManagementFactory.getRuntimeMXBean().getName();
        if (StringUtil.isNotBlank(name)) {
            /*
             * GET jvmPid
             */
            mpid.append(name.split("@")[0]);
        }
        /*
         * MAC + PID 的 hashcode 获取16个低位
         */
        return (mpid.toString().hashCode() & 0xffff) % (maxWorkerId + 1);
    }

    /**
     * 数据标识id部分
     *
     * @param maxDatacenterId 最大的数据中心id
     * @return 返回随机数
     */
    protected long getDatacenterId(long maxDatacenterId) {
        long id = 1L;
        byte[] mac = null;
        try {
            Enumeration<NetworkInterface> allNetworkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (allNetworkInterfaces.hasMoreElements() && null == mac) {
                NetworkInterface networkInterface = allNetworkInterfaces.nextElement();
                Enumeration<InetAddress> allInetAddress = networkInterface.getInetAddresses();
                while (allInetAddress.hasMoreElements() && null == mac) {
                    InetAddress ipAddress = allInetAddress.nextElement();
                    if (ipAddress instanceof Inet4Address) {
                        NetworkInterface network = NetworkInterface.getByInetAddress(ipAddress);
                        mac = network.getHardwareAddress();
                    }
                }
            }
            if (null != mac) {
                id = ((0x000000FF & (long) mac[mac.length - 1])
                        | (0x0000FF00 & (((long) mac[mac.length - 2]) << 8))) >> 6;
                id = id % (maxDatacenterId + 1);
            }
        } catch (Exception e) {
            throw new BusinessException("getDatacenterId:generator id error ", e);
        }
        return id;
    }

    /**
     * 生成Id随机数
     *
     * @return id随机数
     */
    @Override
    public String generateId() {
        return String.valueOf(nextId());
    }
}
