package tech.mhuang.pacebox.core.compress;

import java.io.IOException;
import java.util.Map;

/**
 * 压缩工具类整合接口
 *
 * @author yuanhang.huang
 * @since 1.0.0
 */
public interface BaseCompress {

    BaseCompress getInstance();

    /**
     * 获取handler集合
     * @return
     */
    Map<String, BaseCompressHandler> getHandlerMap();

    /**
     * 添加handler
     * @param key
     * @param handler
     */
    void addHandler(String key, BaseCompressHandler handler);

    /**
     * 删除handler
     * @param key
     */
    void delHandler(String key);

    /**
     * 压缩文件，默认使用zip
     * @param sourcePath
     * @param destFile
     * @param deep
     * @param cover
     * @throws IOException
     */
    void compress(String sourcePath, String destFile, boolean deep, boolean cover) throws IOException, InterruptedException;

    /**
     * 压缩文件
     * @param sourcePath
     * @param destFile
     * @param deep
     * @param cover
     * @param key
     * @throws IOException
     * @throws InterruptedException
     */
    void compress(String sourcePath, String destFile, boolean deep, boolean cover, String key) throws IOException, InterruptedException;

    /**
     * 解压文件，根据后辍自动识别
     * @param sourceFile
     * @param destDir
     * @param deep
     * @param cover
     * @throws IOException
     * @throws InterruptedException
     */
    void decompress(String sourceFile, String destDir, boolean deep, boolean cover) throws IOException, InterruptedException;

    /**
     * 解压文件
     * @param sourceFile
     * @param destDir
     * @param deep
     * @param cover
     * @param key
     * @throws IOException
     * @throws InterruptedException
     */
    void decompress(String sourceFile, String destDir, boolean deep, boolean cover, String key) throws IOException, InterruptedException;

}
