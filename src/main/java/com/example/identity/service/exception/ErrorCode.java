package com.example.identity.service.exception;

public enum ErrorCode {
    USER_EXISTED(1001, "user existed"),
    USER_NOTEXSTED(1002, "ID not existed"),
    INVALID_KEY(1003, "invalid key"),
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error"),
    USERNAME_INVALID(1004, "USERNAME  MUST BE AT LEAST 3 CHARACTER"),
    PASSWORD_INVALID(1005, "PASSWORD MUST BE AT LEAST 8 CHARACTER"),
    UNAUTHENTICATED(1006, "UNAUTHENTICATED");

    ErrorCode(int code, String message){
        this.code=code;
        this.message=message;
    }

    private int code;
    private String message;





    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

}
