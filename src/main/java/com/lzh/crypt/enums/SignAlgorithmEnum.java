package com.lzh.crypt.enums;

/**
 * @author zhehen.lu
 * @date 2025/8/10 19:53
 */
public enum SignAlgorithmEnum {

    MD5_WITH_RSA("MD5WithRSA"), SHA256_WITH_RSA("SHA256WithRSA");

    private final String signType;

    private SignAlgorithmEnum(String signType) {
        this.signType = signType;
    }

    /**
     * @return the signType
     */
    public String getSignType() {
        return signType;
    }

}