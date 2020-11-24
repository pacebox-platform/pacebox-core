package tech.mhuang.pacebox.core.compress;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * 用命令实现的RAR压缩工具类
 *
 * @author yuanhang.huang
 * @since 1.0.0
 */
public class RarCmdCompressHandler implements BaseCompressHandler {

    /**
     * 后缀标识
     */
    public static final String SUFFIX = ".rar";

    /**
     * code标识
     */
    public static final String CODE = "RAR";

    /**
     * Linux 中的压缩命令
     */
    private static final String CMD_RAR = "rar";

    /**
     * Linux 中的解压命令
     */
    private static final String CMD_UNRAR = "unrar";

    /**
     * win系统中必须设置”WinRAR.EXE“的路径
     */
    private static String WIN_RAR_EXE_PATH = null;

    /**
     * 当前系统
     */
    public static final String OS_NAME = System.getProperty("os.name");


    @Override
    public boolean match(String fileName) {
        return fileName.endsWith(SUFFIX);
    }

    @Override
    public void compress(String sourcePath, String destFile, boolean deep, boolean cover) throws IOException, InterruptedException {
        rarCmd(sourcePath, destFile, false, false);
    }

    @Override
    public void decompress(String sourceFile, String destDir, boolean deep, boolean cover) throws IOException, InterruptedException {
        unRarCmd(sourceFile, destDir, false, false);
    }

    public String getWinRarExePath() {
        return WIN_RAR_EXE_PATH;
    }

    public void setWinRarExePath(String winRarExePath) {
        WIN_RAR_EXE_PATH = winRarExePath;
    }

    /**
     * 用linux命令压缩
     * @param sourcePath    源文件/文件夹路径
     * @param destFile      压缩目标文件名
     * @param cover         是否覆盖
     * @throws IOException
     * @throws InterruptedException
     */
    public static void rarCmd(String sourcePath, String destFile, boolean cover, boolean deep) throws IOException,InterruptedException {
        StringBuffer cmd = new StringBuffer();
        if(OS_NAME.toLowerCase().contains("windows")) {
            if(WIN_RAR_EXE_PATH == null) { throw new NullPointerException("WIN_RAR_EXE_PATH = null, win系统下需要设置rar.exe的路径"); }
            cmd = cmd.append(WIN_RAR_EXE_PATH);
        }
        else {
            cmd = cmd.append(CMD_RAR);
        }
        cmd.append(" a -ep1");
        if(deep) {cmd.append(" -r");}
        cmd = cover ? cmd.append(" -o+") : cmd.append(" -o-");
        cmd.append(" ").append(destFile).append(" ").append(sourcePath);
        doCmd(cmd.toString());
    }

    /**
     * 用linux命令解压
     * @param sourceFile    源文件
     * @param destDir       解压目录
     * @param deep          是否深度递归解压
     * @param cover         是否覆盖
     * @throws IOException
     * @throws InterruptedException
     */
    public static void unRarCmd(String sourceFile, String destDir, boolean cover, boolean deep) throws IOException,InterruptedException {
        StringBuffer cmd = new StringBuffer();
        if(OS_NAME.toLowerCase().contains("windows")) {
            if(WIN_RAR_EXE_PATH == null) { throw new NullPointerException("WIN_RAR_EXE_PATH = null, win系统下需要设置rar.exe的路径");}
            cmd = cmd.append(WIN_RAR_EXE_PATH);
        } else {
            cmd = cmd.append(CMD_UNRAR);
        }
        cmd.append(" x");
        if(deep) {cmd.append(" -r");}
        cmd = cover ? cmd.append(" -o+") : cmd.append(" -o-");
        cmd.append(" ").append(sourceFile).append(" ").append(destDir);
        doCmd(cmd.toString());
    }

    /**
     * 执行命令
     * @param cmd
     * @return
     * @throws IOException
     * @throws InterruptedException
     */
    public static boolean doCmd(String cmd) throws IOException,InterruptedException {
        Runtime rt = Runtime.getRuntime();
        Process ps = rt.exec(cmd);
        try(BufferedReader br = new BufferedReader(new InputStreamReader(ps.getInputStream()))) {
            StringBuffer sb = new StringBuffer();
            String line;
            while ((line = br.readLine()) != null) { sb.append(line).append("\n"); }
            return ps.waitFor() != 0 ? false : true;
        }
    }

}
