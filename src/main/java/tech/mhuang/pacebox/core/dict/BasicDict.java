package tech.mhuang.pacebox.core.dict;

import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.core.util.ObjectUtil;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 字典类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class BasicDict extends LinkedHashMap<String, Object> implements Map<String,Object> {

    public BasicDict() {
        super();
    }

    public BasicDict(int initialCapacity) {
        super(initialCapacity);
    }

    public BasicDict(int initialCapacity, float loadFactor) {
        super(initialCapacity, loadFactor);
    }

    public <T> BasicDict(Map<String, T> m) {
        super(m);
    }

    /**
     * set集合后可继续进行操作
     *
     * @param key   键
     * @param value 值
     * @return BasicDict
     */
    public <T> BasicDict set(String key, T value) {
        super.put(key, value);
        return this;
    }

    /**
     * 根据键获取对应字典的值.
     *
     * @param key 键
     * @param <T> 转换后值的类型
     * @return 转换后的对象
     */
    public <T> T get(String key) {
        return (T) get(key, Object.class);
    }

    /**
     * 根据健获取对应字典的值
     *
     * @param key          键
     * @param defaultValue 默认值
     * @param <T>          转换后值的类型
     * @return 转换后的对象
     */
    public <T> T get(String key, T defaultValue) {
        return (T) super.getOrDefault(key, defaultValue);
    }

    public <T> T get(String key, T defaultValue,Class<T> defaultClass) {
        T data = get(key,defaultClass);
        if(ObjectUtil.isEmpty(data)){
            data = defaultValue;
        }
        return data;
    }
    /**
     * 转换
     * @param key 对象
     * @param defaultClass 默认类型
     * @return 结果
     * @param <T> 对象得类型
     * @since 1.1.7
     */
    public <T> T get(String key,Class<T> defaultClass){
        CheckAssert.check(defaultClass, "not class");
        return (T) super.get(key);
    }
}
