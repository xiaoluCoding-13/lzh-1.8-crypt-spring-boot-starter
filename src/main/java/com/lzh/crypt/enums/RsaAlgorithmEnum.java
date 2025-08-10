package com.lzh.crypt.enums;

/**
 * @author zhehen.lu
 * @date 2025/8/10 19:51
 */
public enum RsaAlgorithmEnum {
    RSA("RSA"), RSA_ECB_OAEPWithSHA_1AndMGF1Padding("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");

    private final String value;

    private RsaAlgorithmEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
