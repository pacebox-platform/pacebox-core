package tech.mhuang.pacebox.core.codec;


/**
 * base64编码
 *
 * @author mhuang
 * @since 1.1.10-jdk21
 */
public class Base64 implements Encoder<byte[], String>, Decoder<CharSequence, byte[]> {
    public static final Base64 CODEC_LOWER = new Base64(true);
    public static final Base64 CODEC_UPPER = new Base64(false);
    private final java.util.Base64.Decoder decoder;
    private final java.util.Base64.Encoder encoder;

    /**
     * 转换器
     *
     * @param useHex 在76个char之后是CRLF还是EOF
     */
    public Base64(boolean useHex) {
        if (useHex) {
            encoder = java.util.Base64.getMimeEncoder();
            decoder = java.util.Base64.getMimeDecoder();
        } else {
            encoder = java.util.Base64.getEncoder();
            decoder = java.util.Base64.getDecoder();
        }
    }

    @Override
    public byte[] decode(CharSequence data) {
        return decoder.decode(data.toString());
    }

    @Override
    public String encode(byte[] data) {
        return encoder.encodeToString(data);
    }
}
