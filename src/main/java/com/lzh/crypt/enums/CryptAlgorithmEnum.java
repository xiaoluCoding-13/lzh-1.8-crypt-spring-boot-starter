package com.lzh.crypt.enums;

/**
 * @author zhehen.lu
 * @date 2025/8/10 19:50
 */
public enum CryptAlgorithmEnum {
    RSA("RSA"), AES("AES"), AES_128_CBC_PKCS7("AES/CBC/PKCS7Padding");

    private final String algorithm;

    private CryptAlgorithmEnum(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getAlgorithm() {
        return algorithm;
    }
}
