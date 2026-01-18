package com.exam.portal.exception;

import org.springframework.web.bind.annotation.*;
import com.exam.portal.payload.ApiResponse;

@RestControllerAdvice
public class GlobalException {

 @ExceptionHandler(Exception.class)
 public ApiResponse<String> handle(Exception e){

   return new ApiResponse<>("error", e.getMessage());

 }

}
