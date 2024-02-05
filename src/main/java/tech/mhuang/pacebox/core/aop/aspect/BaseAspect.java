package tech.mhuang.pacebox.core.aop.aspect;

import java.lang.reflect.Method;

/**
 * 切面接口
 */
public interface BaseAspect {

    /**
     * 开始执行
     *
     * @param target 目标类
     * @param method 目标接口
     * @param args   参数
     * @return 执行结果
     */
    boolean before(Object target, Method method, Object[] args);

    /**
     * 执行完成
     *
     * @param target    目标类
     * @param method    目标接口
     * @param args      参数
     * @param returnVal 应答
     * @return 结束结果
     */
    boolean after(Object target, Method method, Object[] args, Object returnVal);

    /**
     * 异常
     *
     * @param target 目标类
     * @param method 目标接口
     * @param args   参数
     * @param e      异常
     * @return 异常结果
     */
    boolean error(Object target, Method method, Object[] args, Throwable e);
}
