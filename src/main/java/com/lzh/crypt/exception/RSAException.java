package com.lzh.crypt.exception;

/**
 * @author zhehen.lu
 * @date 2025/8/10 19:51
 */
public class RSAException extends CryptException {

    public RSAException(String message) {
        super(message);
    }

    public RSAException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public RSAException(String message, Throwable cause) {
        super(message, cause);
    }

    public RSAException(Throwable cause) {
        super(cause);
    }

    public RSAException(ErrorCode errorCode) {
        super(errorCode);
    }

    private static final long serialVersionUID = -3736456626108840626L;

}
