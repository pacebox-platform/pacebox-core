package tech.mhuang.pacebox.core.random;

import java.util.OptionalInt;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 随机数工具类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class RandomUtil {

    /**
     * 根据最小最大范围值获取随机数
     *
     * @param min 最小值
     * @param max 最大值
     * @return 返回随机数
     */
    public static int getInRange(int min, int max) {
        OptionalInt intOpt = ThreadLocalRandom.current().ints(min, max).findFirst();
        if(intOpt.isPresent()){
            return intOpt.getAsInt();
        }
        return 0;
    }

    /**
     * 获取随机值
     *
     * @return 随机数
     */
    public static int nextInt() {
        return ThreadLocalRandom.current().nextInt();
    }
}
