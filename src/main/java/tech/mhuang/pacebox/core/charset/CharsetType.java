package tech.mhuang.pacebox.core.charset;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * 集合工具类
 *
 * @author mhuang
 * @since 1.1.8
 */
public class CharsetType {

    public static final Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
    public static final String ISO_8859_1_NAME = ISO_8859_1.name();
    public static final Charset UTF_8 = StandardCharsets.UTF_8;
    public static final String UTF_8_NAME = UTF_8.name();
    public static final Charset ASCII = StandardCharsets.US_ASCII;
    public static final String ASCII_NAME = ASCII.name();
}
