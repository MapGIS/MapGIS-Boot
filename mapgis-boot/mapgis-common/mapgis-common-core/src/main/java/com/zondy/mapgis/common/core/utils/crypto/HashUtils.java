package com.zondy.mapgis.common.core.utils.crypto;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * 通用哈希工具类（SHA-256）
 *
 * @author xiongbo
 * @since 2026/1/8 17:10
 */
public class HashUtils {
    /**
     * SHA-256 哈希（返回小写 hex）
     */
    public static String sha256Hex(String input) {
        return hash("SHA-256", input);
    }

    private static String hash(String algorithm, String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            byte[] bytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Hash failed", e);
        }
    }
}
