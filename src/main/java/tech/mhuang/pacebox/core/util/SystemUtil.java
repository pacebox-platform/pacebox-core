package tech.mhuang.pacebox.core.util;

import java.io.File;

/**
 * 系统工具
 *
 * @author mhuang
 */
public class SystemUtil {

    public static String getJavaVersion(){
        return System.getProperty("java.version");
    }

    public static String getOsVersion(){
        return System.getProperty("os.version");
    }
    public static String getOsName(){
        return System.getProperty("os.name");
    }

    public static String getUserHome(){
        return System.getProperty("user.home");
    }

    public static String getUserDir(){
        return System.getProperty("user.dir");
    }

    public static String getFileSeparator(){
        return File.separator;
    }

}