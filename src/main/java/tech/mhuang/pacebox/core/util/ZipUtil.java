package tech.mhuang.pacebox.core.util;

import tech.mhuang.pacebox.core.io.IOUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * zip压缩工具
 *
 * @author yuanhang.huang
 * @since 1.0.7
 */
public class ZipUtil {


    /**
     * 压缩成ZIP 方法
     *
     * @param srcDir 压缩文件夹路径
     * @param out              压缩文件输出流
     * @param KeepDirStructure 是否保留原来的目录结构,true:保留目录结构;
     *                         false:所有文件跑到压缩包根目录下(注意：不保留目录结构可能会出现同名文件,会压缩失败)
     * @throws RuntimeException 压缩失败会抛出运行时异常
     * @throws IOException IO异常
     */
    public static void toZip(String srcDir, OutputStream out, boolean KeepDirStructure) throws RuntimeException, IOException {
        try(ZipOutputStream zos = new ZipOutputStream(out);) {
            File sourceFile = new File(srcDir);
            compress(sourceFile, zos, sourceFile.getName(), KeepDirStructure);
        }
    }

    /**
     * 压缩成ZIP 方法
     *
     * @param srcFiles 需要压缩的文件列表
     * @param out 压缩文件输出流
     * @throws IOException 压缩失败会抛出运行时异常
     */
    public static void toZip(List<File> srcFiles, OutputStream out) throws IOException {
        try(ZipOutputStream zos = new ZipOutputStream(out)) {
            for (File srcFile : srcFiles) {
                zos.putNextEntry(new ZipEntry(srcFile.getName()));
                try(FileInputStream in = new FileInputStream(srcFile)) {
                    IOUtil.copyLarge(in,zos);
                    zos.closeEntry();
                }
            }
        }
    }


    /**
     * 递归压缩方法
     *
     * @param sourceFile       源文件
     * @param zos              zip输出流
     * @param name             压缩后的名称
     * @param KeepDirStructure 是否保留原来的目录结构,true:保留目录结构;
     *                         false:所有文件跑到压缩包根目录下(注意：不保留目录结构可能会出现同名文件,会压缩失败)
     * @throws Exception
     */
    private static void compress(File sourceFile, ZipOutputStream zos, String name,
                                 boolean KeepDirStructure) throws IOException {
        if (sourceFile.isFile()) {
            // 向zip输出流中添加一个zip实体，构造器中name为zip实体的文件的名字
            zos.putNextEntry(new ZipEntry(name));
            // copy文件到zip输出流中
            try(FileInputStream in = new FileInputStream(sourceFile)) {
                IOUtil.copyLarge(in,zos);
                // Complete the entry
                zos.closeEntry();
            }
        } else {
            //是文件夹
            File[] listFiles = sourceFile.listFiles();
            if (CollectionUtil.isEmpty(listFiles)) {
                // 需要保留原来的文件结构时,需要对空文件夹进行处理
                if (KeepDirStructure) {
                    // 空文件夹的处理
                    zos.putNextEntry(new ZipEntry(name + File.separator));
                    // 没有文件，不需要文件的copy
                    zos.closeEntry();
                }
            } else {
                for (File file : listFiles) {
                    // 判断是否需要保留原来的文件结构
                    String fileName;
                    if (KeepDirStructure) {
                        fileName = new StringBuilder().append(name).append(File.separator).append(file.getName()).toString();
                        // 注意：file.getName()前面需要带上父文件夹的名字加一斜杠,
                        // 不然最后压缩包中就不能保留原来的文件结构,即：所有文件都跑到压缩包根目录下了
                    } else {
                        fileName = file.getName();
                    }
                    compress(file, zos, fileName, KeepDirStructure);
                }
            }
        }
    }

}
