package com.example.identity.service.exception;

public class AppException extends RuntimeException{

    public AppException(ErrorCode errorCode) {
        super(errorCode.getMessage());//kees thừa errocode
        this.errorCode = errorCode;
    }

    private ErrorCode  errorCode;


    public ErrorCode getErrorCode() {
        return errorCode;
    }
    public void setErrorCode(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

}
