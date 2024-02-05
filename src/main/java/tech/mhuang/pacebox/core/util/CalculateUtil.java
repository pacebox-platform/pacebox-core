package tech.mhuang.pacebox.core.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 计算
 *
 * @author mhuang
 * @since 1.1.10
 */
public class CalculateUtil {

    private static final int DEFAULE_SCALE = 2;
    private static final int LONG_DEFAULT_SCALE = 0;
    private static final RoundingMode DEFAULT_HALF_UP = RoundingMode.HALF_UP;

    public static long add(long v1,long v2){
        BigDecimal b1 = new BigDecimal(Long.toString(v1));
        BigDecimal b2 = new BigDecimal(Long.toString(v2));
        return add(b1,b2).longValue();
    }

    public static double add(double v1,double v2){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return add(b1,b2).doubleValue();
    }

    public static BigDecimal add(BigDecimal v1,BigDecimal v2){
        return v1.add(v2);
    }

    public static long subtract(long v1,long v2){
        BigDecimal b1 = new BigDecimal(Long.toString(v1));
        BigDecimal b2 = new BigDecimal(Long.toString(v2));
        return subtract(b1,b2).longValue();
    }

    public static double subtract(double v1,double v2){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return subtract(b1,b2).doubleValue();
    }

    public static BigDecimal subtract(BigDecimal v1,BigDecimal v2){
        return v1.subtract(v2);
    }

    public static long multiply(long v1,long v2){
        BigDecimal b1 = new BigDecimal(Long.toString(v1));
        BigDecimal b2 = new BigDecimal(Long.toString(v2));
        return multiply(b1,b2).longValue();
    }

    public static double multiply(double v1,double v2){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return multiply(b1,b2).doubleValue();
    }

    public static BigDecimal multiply(BigDecimal v1,BigDecimal v2){
        return v1.multiply(v2);
    }

    public static long divide(long v1,long v2){
        return divide(v1,v2,DEFAULT_HALF_UP);
    }

    public static long divide(long v1,long v2,RoundingMode roundingMode){
        BigDecimal b1 = new BigDecimal(Long.toString(v1));
        BigDecimal b2 = new BigDecimal(Long.toString(v2));
        return divide(b1,b2,LONG_DEFAULT_SCALE,roundingMode).longValue();
    }

    public static double divide(double v1,double v2){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return divide(b1,b2,DEFAULE_SCALE,DEFAULT_HALF_UP).doubleValue();
    }

    public static double divide(double v1,double v2,int scale){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return divide(b1,b2,scale,DEFAULT_HALF_UP).doubleValue();
    }

    public static double divide(double v1,double v2,RoundingMode roundingMode){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return divide(b1,b2,DEFAULE_SCALE,roundingMode).doubleValue();
    }

    public static double divide(double v1,double v2,int scale,RoundingMode roundingMode){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return divide(b1,b2,scale,roundingMode).doubleValue();
    }

    public static BigDecimal divide(BigDecimal v1,BigDecimal v2){
        return divide(v1,v2,DEFAULE_SCALE,DEFAULT_HALF_UP);
    }

    public static BigDecimal divide(BigDecimal v1,BigDecimal v2,int scale){
        return divide(v1,v2,scale,DEFAULT_HALF_UP);
    }

    public static BigDecimal divide(BigDecimal v1,BigDecimal v2,RoundingMode roundingMode){
        return divide(v1,v2,DEFAULE_SCALE,roundingMode);
    }

    public static BigDecimal divide(BigDecimal v1,BigDecimal v2,int scale,RoundingMode roundingMode){
        return v1.divide(v2,scale,roundingMode);
    }

    public static double scale(double v1){
        return scale(v1,DEFAULE_SCALE,DEFAULT_HALF_UP);
    }

    public static double scale(double v1,int scale){
        return scale(v1,scale,DEFAULT_HALF_UP);
    }

    public static double scale(double v1,RoundingMode roundingMode){
        return scale(v1,DEFAULE_SCALE,roundingMode);
    }

    public static double scale(double v1,int scale,RoundingMode roundingMode){
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        return scale(b1,scale,roundingMode).doubleValue();
    }

    public static BigDecimal scale(BigDecimal v1){
        return scale(v1,DEFAULE_SCALE,DEFAULT_HALF_UP);
    }

    public static BigDecimal scale(BigDecimal v1,int scale){
        return scale(v1,scale,DEFAULT_HALF_UP);
    }

    public static BigDecimal scale(BigDecimal v1,RoundingMode roundingMode){
        return scale(v1,DEFAULE_SCALE,roundingMode);
    }

    public static BigDecimal scale(BigDecimal v1, int scale, RoundingMode roundingMode){
        return v1.setScale(scale,roundingMode);
    }
}
