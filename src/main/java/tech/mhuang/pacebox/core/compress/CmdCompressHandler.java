package tech.mhuang.pacebox.core.compress;

/**
 * 命令压缩解压基础接口
 *
 * @author yuanhang.huang
 * @since 1.0.9
 */
public interface CmdCompressHandler extends BaseCompressHandler {

    /**
     * 获取命令程序所在文件夹路径
     * @return
     */
    String getCmdDir();

    /**
     * 设置命令程序所在文件夹路径
     * @param cmdDir
     */
    void setCmdDir(String cmdDir);

}
