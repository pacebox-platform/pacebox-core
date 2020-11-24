package tech.mhuang.pacebox.core.compress;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 压缩工具类模板整合实现
 *
 * @author yuanhang.huang
 * @since 1.0.0
 */
public class CompressTemplate implements BaseCompress {

    private static Map<String, BaseCompressHandler> handlerMap = new ConcurrentHashMap<>();

    private static CompressTemplate compressTemplate = new CompressTemplate();

    private CompressTemplate() {

        handlerMap.put(ZipCompressHandler.CODE, new ZipCompressHandler());
        handlerMap.put(RarCmdCompressHandler.CODE, new RarCmdCompressHandler());

    }

    @Override
    public BaseCompress getInstance() {
        return compressTemplate;
    }

    @Override
    public Map<String, BaseCompressHandler> getHandlerMap() {
        return handlerMap;
    }

    @Override
    public void addHandler(String key, BaseCompressHandler handler) {
        handlerMap.put(key, handler);
    }

    @Override
    public void delHandler(String key) {
        handlerMap.remove(key);
    }

    @Override
    public void compress(String sourcePath, String destFile, boolean deep, boolean cover) throws IOException, InterruptedException {
        handlerMap.get(ZipCompressHandler.CODE).compress(sourcePath, destFile, deep, cover);
    }

    @Override
    public void compress(String sourcePath, String destFile, boolean deep, boolean cover, String key) throws IOException, InterruptedException {
        handlerMap.get(key).compress(sourcePath, destFile, deep, cover);
    }

    @Override
    public void decompress(String sourceFile, String destDir, boolean deep, boolean cover, String key) throws IOException, InterruptedException {
        handlerMap.get(key).decompress(sourceFile, destDir, deep, cover);
    }

    @Override
    public void decompress(String sourceFile, String destDir, boolean deep, boolean cover) throws IOException, InterruptedException {
        for (BaseCompressHandler handler : handlerMap.values()) {
            if(handler.match(sourceFile)) {
                handler.decompress(sourceFile, destDir, deep, cover);
            }
        }
    }
}
