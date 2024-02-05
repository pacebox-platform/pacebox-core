package tech.mhuang.pacebox.core.util;

import tech.mhuang.pacebox.core.charset.CharsetType;
import tech.mhuang.pacebox.core.codec.Base64;
import tech.mhuang.pacebox.core.exception.BusinessException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/**
 * 证书工具类
 *
 * @author mhuang
 * @since 1.1.7
 */
public class CertificateUtil {

    /**
     *  根据证书文本获取证书
     * @param certContent 证书文本
     * @return 证书
     * @since 1.1.7-jdk21
     */
    public String getCertByContent(String certContent) {
        try (ByteArrayInputStream inStream = new ByteArrayInputStream(certContent.getBytes(CharsetType.UTF_8))) {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            X509Certificate cert = (X509Certificate) cf.generateCertificate(inStream);
            PublicKey publicKey = cert.getPublicKey();
            return Base64.CODEC_UPPER.encode(publicKey.getEncoded());
        } catch (CertificateException | IOException e) {
            throw new BusinessException(e);
        }
    }
}
