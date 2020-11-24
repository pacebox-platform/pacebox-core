package tech.mhuang.pacebox.core.compress;

import java.io.IOException;

/**
 * 压缩工具类基础接口
 *
 * @author yuanhang.huang
 * @since 1.0.0
 */
public interface BaseCompressHandler {

    /**
     * 检查文件名字后辍是否匹配
     * @param fileName
     * @return
     */
    boolean match(String fileName);

    /**
     * 压缩文件
     * @param sourcePath    源文件/文件夹
     * @param destFile  压缩文件
     * @param deep  深度压缩（递归）
     * @param cover 覆盖文件
     * @throws IOException
     * @throws InterruptedException
     */
    void compress(String sourcePath, String destFile, boolean deep, boolean cover) throws IOException, InterruptedException, RuntimeException;

    /**
     * 解压文件
     * @param sourceFile    源文件
     * @param destDir   解压目录
     * @param deep  深度压缩（递归）
     * @param cover 覆盖文件
     * @throws IOException
     * @throws InterruptedException
     */
    void decompress(String sourceFile, String destDir, boolean deep, boolean cover) throws IOException, InterruptedException, RuntimeException;


}
