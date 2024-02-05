package tech.mhuang.pacebox.core.annotation;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class AnnotationUtil {

    public static <T extends Annotation> T getAnnotation(Field field, Class<T> clazz){
        return field.getAnnotation(clazz);
    }

    public static <D,T extends Annotation> T getAnnotation(Class<D> superClass, Class<T> clazz){
        return superClass.getAnnotation(clazz);
    }

    public static <D,T extends Annotation> T getAnnotation(D superClass, Class<T> clazz){
        return superClass.getClass().getAnnotation(clazz);
    }

    public static <T extends Annotation> T getAnnotation(Method method, Class<T> clazz){
        return method.getAnnotation(clazz);
    }
}
