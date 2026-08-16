package com.example.identity.service.exception;

import com.example.identity.service.dto.request.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice //đánh dấu đây là nơi xử lý exception thì đánh dấu là @ControllerAdvice

public class GlobalExceptionHandller {
//    @ExceptionHandler(value = RuntimeException.class)  //cũ
//    ResponseEntity<String> handleException(RuntimeException ex){
//        return ResponseEntity.badRequest().body(ex.getMessage());
//    }


    //mới
    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiResponse> handleAppException(AppException ex){
        ErrorCode errorCode = ex.getErrorCode();
        ApiResponse apiResponse = new ApiResponse();

        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());

        return ResponseEntity.badRequest().body(apiResponse);
    }



//cũ
//    @ExceptionHandler(value = MethodArgumentNotValidException.class)
//    ResponseEntity<String> handlerValidation(MethodArgumentNotValidException ex){
//        return ResponseEntity.badRequest().body(ex.getFieldError().getDefaultMessage());
//    }

    //mới
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ApiResponse> handlerValidation(MethodArgumentNotValidException ex){
        //xảy ra khi các dữ liệu vào ko đugns định dạng khai báo size
        String enumKey= ex.getFieldError().getDefaultMessage();


        ErrorCode errorCode= ErrorCode.INVALID_KEY;

        try {
            errorCode = ErrorCode.valueOf(enumKey);
        } catch (IllegalArgumentException e) {

        }


        ApiResponse apiResponse = new ApiResponse();

        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());

        return ResponseEntity.badRequest().body(apiResponse);
    }



}
