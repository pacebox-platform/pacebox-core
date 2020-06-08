package tech.mhuang.pacebox.core.interceptor;

/**
 *
 * 基础拦截接口类
 *
 * @author mhuang
 * @since 1.0.2
 */
public interface BaseInterceptor<Q,R>{

    /**
     * 请求前执行拦截
     * @param data
     */
    void onRequest(Q data);

    /**
     * 请求后应答处理
     * @param data
     */
    void onResponse(R data);

    /**
     * 请求异常处理
     * @param e 异常
     */
    void onError(Throwable e);
}
