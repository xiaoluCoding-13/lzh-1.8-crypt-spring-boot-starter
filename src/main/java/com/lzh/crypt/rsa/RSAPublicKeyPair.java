package com.lzh.crypt.rsa;

import com.lzh.crypt.enums.RsaAlgorithmEnum;
import com.lzh.crypt.enums.SignAlgorithmEnum;
import com.lzh.crypt.exception.ErrorCode;
import com.lzh.crypt.exception.RSAException;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.Cipher;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

/**
 * @author zhehen.lu
 * @date 2025/8/10 19:53
 */
public class RSAPublicKeyPair {
    private RSAPublicKey rsaPublicKey;

    private String algorithm = "RSA";

    private String signAlgorithm = "MD5withRSA";

    public RSAPublicKeyPair(RSAPublicKey rsaPublicKey, SignAlgorithmEnum signAlgorithmEnum) {
        this.rsaPublicKey = rsaPublicKey;
        this.signAlgorithm = signAlgorithmEnum.getSignType();
    }

    public RSAPublicKeyPair(RSAPublicKey rsaPublicKey) {
        this.rsaPublicKey = rsaPublicKey;
    }

    public RSAPublicKeyPair(RSAPublicKey rsaPublicKey, SignAlgorithmEnum signAlgorithmEnum, RsaAlgorithmEnum rsaAlgorithmEnum) {
        this.rsaPublicKey = rsaPublicKey;
        this.signAlgorithm = signAlgorithmEnum.getSignType();
        this.algorithm = rsaAlgorithmEnum.getValue();
    }

    public RSAPublicKeyPair(String publicKeyBase64) {
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.decodeBase64(publicKeyBase64));
        KeyFactory keyFactory;
        try {
            keyFactory = KeyFactory.getInstance(algorithm);
            this.rsaPublicKey = (RSAPublicKey) keyFactory.generatePublic(x509EncodedKeySpec);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RSAException(ErrorCode.RSA_PUBLIC_ERROR.getErrorMsg(),e);
        }
    }

    public RSAPublicKeyPair(String publicKeyBase64, String algorithm, String signAlgorithm) {
        this.algorithm = algorithm;
        this.signAlgorithm = signAlgorithm;
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.decodeBase64(publicKeyBase64));
        KeyFactory keyFactory;
        try {
            keyFactory = KeyFactory.getInstance(algorithm);
            this.rsaPublicKey = (RSAPublicKey) keyFactory.generatePublic(x509EncodedKeySpec);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RSAException(ErrorCode.RSA_PUBLIC_ERROR.getErrorMsg(),e);
        }
    }

    /**
     * @return the algorithm
     */
    public String getAlgorithm() {
        return algorithm;
    }

    /**
     * @param algorithm the algorithm to set
     */
    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    /**
     * @return the signAlgorithm
     */
    public String getSignAlgorithm() {
        return signAlgorithm;
    }

    /**
     * @param signAlgorithm the signAlgorithm to set
     */
    public void setSignAlgorithm(String signAlgorithm) {
        this.signAlgorithm = signAlgorithm;
    }

    public RSAPublicKey getRsaPublicKey() {
        return rsaPublicKey;
    }

    public void setRsaPublicKey(RSAPublicKey rsaPublicKey) {
        this.rsaPublicKey = rsaPublicKey;
    }

    public String getPublickeyBase64() {
        return Base64.encodeBase64String(rsaPublicKey.getEncoded());
    }

    public boolean verifyPublicKey(byte[] content, byte[] sign) {
        try {
            Signature signature = Signature.getInstance(signAlgorithm);
            signature.initVerify(rsaPublicKey);
            signature.update(content);
            return signature.verify(sign);
        } catch (Exception e) {
            throw new RSAException(ErrorCode.RSA_VALIDATION_ERROR.getErrorMsg(),e);
        }
    }

    public byte[] encrypt(byte[] bs) {
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, rsaPublicKey);
            return cipher.doFinal(bs);
        } catch (Exception e) {
            throw new RSAException(ErrorCode.RSA_ENCRYPTION_EXCEPTION.getErrorMsg(),e);
        }
    }

    public byte[] decypt(byte[] bs) {
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE, rsaPublicKey);
            return cipher.doFinal(bs);
        } catch (Exception e) {
            throw new RSAException(ErrorCode.RSA_DECRYPTION_EXCEPTION.getErrorMsg(),e);
        }
    }
}
