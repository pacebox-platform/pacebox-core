package tech.mhuang.pacebox.core.timer;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 解决高并发System.currentTimeMillis卡顿
 *
 * @author mhuang
 * @since 1.0.1
 */
public class SystemClock {

    private final int period;

    private final AtomicLong now;

    private static class InstanceHolder {
        private static final SystemClock INSTANCE = new SystemClock(1);
    }

    private SystemClock(int period) {
        this.period = period;
        this.now = new AtomicLong(System.currentTimeMillis());
        scheduleClockUpdating();
    }

    private static SystemClock instance() {
        return InstanceHolder.INSTANCE;
    }

    private void scheduleClockUpdating() {

        try(ScheduledExecutorService scheduler = new ScheduledThreadPoolExecutor(1, runnable -> {
            Thread thread = new Thread(runnable, "System Clock");
            thread.setDaemon(true);
            return thread;
        })){
            // 创建一个虚拟线程执行器，用于执行具体的任务
            try (ExecutorService virtualThreadExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
                scheduler.scheduleAtFixedRate(() -> {
                    // 将实际要执行的任务提交到虚拟线程执行器中运行
                    virtualThreadExecutor.submit(() -> {
                        // 这里是你的实际任务逻辑，例如：
                        now.set(System.currentTimeMillis());
                        // ... 其他需要执行的操作
                    });
                }, period, period, TimeUnit.MILLISECONDS);
            }
        }
    }

    private long currentTimeMillis() {
        return now.get();
    }

    /**
     * 用来替换原来的System.currentTimeMillis()
     *
     * @return unit时间戳
     */
    public static long now() {
        return instance().currentTimeMillis();
    }
}
