package com.zondy.mapgis.common.core.utils.crypto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.Cipher;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/**
 * RSA加密解密
 * 密钥对生成 http://web.chacuo.net/netrsakeypair
 *
 * @author xiongbo
 * @since 2024/7/8 10:34
 */
public class RsaUtils {
    /**
     * Rsa 公钥
     */
    public static String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAzf11KYZfKGbGUgjfkqMv\n" +
            "hsOXIoVKTGMNjTUY7GRLzD/QuQ2DoC4I0KH66bByV7djXH8zQyaNnKb7cycdpcCm\n" +
            "pRTHmloOdch2kz8QU8PPWs8Uckge3le3c6iPCGvPUjEJA2CavvMd1ZJ6i6f7nKBW\n" +
            "QHOm6OClJjJ4/7aNx5xaheZ0BZzw6Ws39L+KTco03j2h6Kf89AHM+5hHugMo7Eh5\n" +
            "jGQEtmay4t1BDjCgm3LmfJ4HMvld8sJ4nFvyWd9ShBcWw+nONRMLdLcOgPGRwyUn\n" +
            "El5RDdrvHvGhnyDwx2aUzP7kuZ8r7/Xg0vo1Z9iFUXCfffCN3LH0d/4vae5m1KZ7\n" +
            "5wIDAQAB";

    /**
     * Rsa 私钥
     */
    public static String privateKey = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDN/XUphl8oZsZS\n" +
            "CN+Soy+Gw5cihUpMYw2NNRjsZEvMP9C5DYOgLgjQofrpsHJXt2NcfzNDJo2cpvtz\n" +
            "Jx2lwKalFMeaWg51yHaTPxBTw89azxRySB7eV7dzqI8Ia89SMQkDYJq+8x3VknqL\n" +
            "p/ucoFZAc6bo4KUmMnj/to3HnFqF5nQFnPDpazf0v4pNyjTePaHop/z0Acz7mEe6\n" +
            "AyjsSHmMZAS2ZrLi3UEOMKCbcuZ8ngcy+V3ywnicW/JZ31KEFxbD6c41Ewt0tw6A\n" +
            "8ZHDJScSXlEN2u8e8aGfIPDHZpTM/uS5nyvv9eDS+jVn2IVRcJ998I3csfR3/i9p\n" +
            "7mbUpnvnAgMBAAECggEAXlcplKYM6NUBGUslEeSY/LCRhGblW0y2RSi/TGy25kmH\n" +
            "z2joErFiqiK1Zte/1nqQECnVkXiTvN4hJWERy/sKl2qH7CI4oyr3W4KzeJmiWuWi\n" +
            "aKCtOomT5G2bbHDr16nLhfd1h+SSkmDurQ13SAmK1yPgmqFgIblV/09dacErGE1b\n" +
            "m+aCWaosTK+xMgxjsC7xjwPnmVFtfz0zjY0NGnFIe/EqF4t7IIL4N5WuN+NdPOvz\n" +
            "R1QA8bcnPhp0VEejL7hscUFI42xUCvqMreN0VOpmj+VAFE9lEBQPG3GEA0OTo52N\n" +
            "RmQZTs898QKy8xbzyE5pDOhmh9MM2xoVvYgWbqcDiQKBgQD1u+yRkvXfU+wVRSY/\n" +
            "hnP47iQxdBNQyRMl4C7Iq1TQTQXFVsCKnuv3J5raE7jLsJh8O2i7U5Al3G1GSQhE\n" +
            "3R1wUKwIU+FN5dRQNMGnWZMI4xfObVtofvhPY+nHl8swZaL13QZu3a4HlwFWhgJ5\n" +
            "8rBm0UYPkUA5RZyZK0k1UUjIXQKBgQDWmHq/fjMKoY9ATyu+TvjJDodSGoVOZiqH\n" +
            "mtQoPTZ4TknasMFvoNCSz539nVWsfyFn1Vxq/2dU7lVBjpn5AkPglkfyaZSupY84\n" +
            "mciTWl/PM/WhGuUPrtj6Ny83Z+Ki5zMfVThWSdNnP+g45CgnpEuVVOGHFhTaNznp\n" +
            "OACrAOBBEwKBgQCv84Vqnv3qkR7EBCVk6xLzNSE5P9Hs0G0je6hEC1nJZL0zFfD7\n" +
            "0NtIt1ULvX9eae5lVeyh5S2bzn94Cicfl+vSVhE4TUdQDba+T2gyOdMsU97h8i+3\n" +
            "XOLThckJH0lgOAY9YauPiq9nw9ozZ/Ux+HISzNoLn4eK+qssiW/7+13QCQKBgCHe\n" +
            "30DqQlQjO+ECnfzjqhDR4jnrRa8iIQRWQ7Y2Myq58J4718wurbz+WAl3k9YuGq+w\n" +
            "1W1t8nlNRNecEmFjIiOIlMKGN5l5OCnO3AGl+glSQiqzfAQFrOmRXDp6gyMDKuZ/\n" +
            "JO05qcxaIeUY3d2j6OohA5e2vIPUw6cz16cl9D9RAoGAN1NK9bvHkuxIHySTxKAe\n" +
            "1m8R0fuIVhVzjTVi6Y0K6YMTQcpQPSRwjHjQb/dURokk+lsNJO2TmlNHr2JC5Onl\n" +
            "VLdJZg8151EY8wny+p4rOlczSIryCcGpDpV91QYWL7258wqWC6ArORlKLJBBS6/j\n" +
            "qZR0BVSqZEA4Mr8RJLjDTpE=";

    /**
     * 私钥解密
     *
     * @param text 待解密的文本
     * @return 解密后的文本
     */
    public static String decryptByPrivateKey(String text) throws Exception {
        return decryptByPrivateKey(privateKey, text);
    }

    /**
     * 公钥解密
     *
     * @param publicKeyString 公钥
     * @param text            待解密的信息
     * @return 解密后的文本
     */
    public static String decryptByPublicKey(String publicKeyString, String text) throws Exception {
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.decodeBase64(publicKeyString));
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(x509EncodedKeySpec);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, publicKey);
        byte[] result = cipher.doFinal(Base64.decodeBase64(text));
        return new String(result);
    }

    /**
     * 私钥加密
     *
     * @param privateKeyString 私钥
     * @param text             待加密的信息
     * @return 加密后的文本
     */
    public static String encryptByPrivateKey(String privateKeyString, String text) throws Exception {
        PKCS8EncodedKeySpec pkcs8EncodedKeySpec = new PKCS8EncodedKeySpec(Base64.decodeBase64(privateKeyString));
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = keyFactory.generatePrivate(pkcs8EncodedKeySpec);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, privateKey);
        byte[] result = cipher.doFinal(text.getBytes());
        return Base64.encodeBase64String(result);
    }

    /**
     * 私钥解密
     *
     * @param privateKeyString 私钥
     * @param text             待解密的文本
     * @return 解密后的文本
     */
    public static String decryptByPrivateKey(String privateKeyString, String text) throws Exception {
        PKCS8EncodedKeySpec pkcs8EncodedKeySpec5 = new PKCS8EncodedKeySpec(Base64.decodeBase64(privateKeyString));
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = keyFactory.generatePrivate(pkcs8EncodedKeySpec5);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] result = cipher.doFinal(Base64.decodeBase64(text));
        return new String(result);
    }

    /**
     * 公钥加密
     *
     * @param publicKeyString 公钥
     * @param text            待加密的文本
     * @return 加密后的文本
     */
    public static String encryptByPublicKey(String publicKeyString, String text) throws Exception {
        X509EncodedKeySpec x509EncodedKeySpec2 = new X509EncodedKeySpec(Base64.decodeBase64(publicKeyString));
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(x509EncodedKeySpec2);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] result = cipher.doFinal(text.getBytes());
        return Base64.encodeBase64String(result);
    }

    /**
     * 构建RSA密钥对
     *
     * @return 生成后的公私钥信息
     */
    public static RsaKeyPair generateKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(1024);
        KeyPair keyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rsaPublicKey = (RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey rsaPrivateKey = (RSAPrivateKey) keyPair.getPrivate();
        String publicKeyString = Base64.encodeBase64String(rsaPublicKey.getEncoded());
        String privateKeyString = Base64.encodeBase64String(rsaPrivateKey.getEncoded());
        return new RsaKeyPair(publicKeyString, privateKeyString);
    }

    /**
     * RSA密钥对对象
     */
    @Data
    @AllArgsConstructor
    public static class RsaKeyPair {
        private final String publicKey;
        private final String privateKey;
    }
}