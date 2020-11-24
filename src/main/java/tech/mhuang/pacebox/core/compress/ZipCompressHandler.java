package tech.mhuang.pacebox.core.compress;

import tech.mhuang.pacebox.core.file.FileUtil;
import tech.mhuang.pacebox.core.io.IOUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * ZIP压缩工具类
 *
 * @author yuanhang.huang
 * @since 1.0.0
 */
public class ZipCompressHandler implements BaseCompressHandler {

    /**
     * 后缀标识
     */
    public static final String SUFFIX = ".zip";

    /**
     * code标识
     */
    public static final String CODE = "ZIP";

    @Override
    public boolean match(String fileName) {
        return fileName.endsWith(SUFFIX);
    }

    @Override
    public void compress(String sourcePath, String destFile, boolean deep, boolean cover) throws IOException {
        zip(sourcePath, destFile, false, false);
    }

    @Override
    public void decompress(String sourceFile, String destDir, boolean deep, boolean cover) throws IOException {
        unZip(sourceFile, destDir, false, false);
    }

    /**
     * 压缩文件
     * @param sourcePath    源文件/文件夹
     * @param destFile  压缩文件
     * @param deep  深度压缩（递归）
     * @param deep  覆盖原文件
     * @throws RuntimeException
     * @throws IOException
     */
    public static void zip(String sourcePath, String destFile, boolean deep, boolean cover) throws RuntimeException, IOException {
        File source = new File(sourcePath);
        if(!source.exists()) {
            throw new FileNotFoundException(sourcePath + " is not found");
        }
        File dest = new File(destFile);
        if(!dest.exists() || dest.isDirectory()) {
            FileUtil.createFile(dest);
            zip(source, dest, false);
        } else if(dest.exists() && cover) {
            zip(source, dest, false);
        }
    }

    /**
     * 压缩文件
     * @param sourcePath    源文件/文件夹
     * @param destFile  压缩文件
     * @param deep  深度压缩（递归）
     * @throws RuntimeException
     * @throws IOException
     */
    public static void zip(File sourcePath, File destFile, boolean deep) throws RuntimeException, IOException {
        FileOutputStream fos = new FileOutputStream(destFile);
        zip(sourcePath, fos, deep);
    }

    /**
     * 压缩文件
     * @param sourcePath    源文件/文件夹
     * @param fos   文件输出流
     * @param deep  深度压缩（递归）
     * @throws RuntimeException
     * @throws IOException
     */
    public static void zip(File sourcePath, FileOutputStream fos, boolean deep) throws RuntimeException, IOException {
        try(ZipOutputStream zos = new ZipOutputStream(fos)) {
            zip(sourcePath, zos, deep);
        }
    }

    /**
     * 压缩文件
     * @param sourcePath    源文件/文件夹
     * @param zos   压缩文件输出流
     * @param deep  深度压缩（递归）
     * @throws IOException
     */
    private static void zip(File sourcePath, ZipOutputStream zos, boolean deep) throws IOException {
        if(sourcePath.isFile()) {
            zipFile(sourcePath, zos);
        } else {
            File[] files = sourcePath.listFiles();
            if(deep) {
                for (File file: files) {
                    if(file.isFile()) { zipFiles(files, zos); }
                    else { zip(file, zos, deep); }
                }
            } else {
                zipFiles(files, zos);
            }
        }
    }

    /**
     * 多文件压缩ZIP
     * @param files      需要压缩的文件列表
     * @param zos           压缩文件输出流
     * @throws IOException  压缩失败会抛出运行时异常
     */
    public static void zipFiles(File[] files, ZipOutputStream zos) throws IOException {
        for (File file : files) {
            zipFile(file, zos);
        }
    }

    /**
     * 单文件压缩ZIP
     * @param file
     * @param zos
     * @throws IOException
     */
    public static void zipFile(File file, ZipOutputStream zos) throws IOException {
        zos.putNextEntry(new ZipEntry(file.getName()));
        try(FileInputStream in = new FileInputStream(file)) {
            IOUtil.copyLarge(in,zos);
            zos.closeEntry();
        }
    }

    /**
     * zip解压
     *
     * @param sourceFile    zip源文件
     * @param destDir   解压后的目标文件夹
     * @throws IOException
     */
    public static void unZip(String sourceFile, String destDir, boolean deep, boolean cover) throws IOException {
        unZip(new File(sourceFile), new File(destDir), deep, cover);
    }

    /**
     * zip解压
     *
     * @param sourceFile    zip源文件
     * @param destDir   解压后的目标文件夹
     * @throws IOException
     */
    public static void unZip(File sourceFile, File destDir, boolean deep, boolean cover) throws IOException {
        if (!sourceFile.exists()) {
            throw new FileNotFoundException(sourceFile.getPath() + " is not found");
        }
        if(!destDir.exists()) {
            FileUtil.createDirectory(destDir, true);
        }
        try(ZipFile zipFile = new ZipFile(sourceFile)) {
            Enumeration<?> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = (ZipEntry) entries.nextElement();
                String filePath = destDir + File.separator + entry.getName();
                File file = new File(filePath);
                if(file.exists() && !cover) {
                    continue;
                }
                if (entry.isDirectory()) {
                    FileUtil.createFile(file);
                } else {
                    FileUtil.createDirectory(file, true);
                    try(InputStream is = zipFile.getInputStream(entry);
                        FileOutputStream fos = new FileOutputStream(file)) {
                        IOUtil.copyLarge(is,fos);
                    }
                    if(entry.getName().endsWith(SUFFIX) && deep) {
                        File chilDir = new File(file.getName().substring(0, filePath.length() - SUFFIX.length()));
                        FileUtil.createDirectory(chilDir, true);
                        unZip(file, chilDir, cover, deep);
                    }
                }
            }
        }
    }

}
