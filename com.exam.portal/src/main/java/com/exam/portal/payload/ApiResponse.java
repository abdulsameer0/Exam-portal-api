package com.exam.portal.payload;


public class ApiResponse<T> {

 private String message;
 private T data;

 public ApiResponse(String m, T d){
   this.message = m;
   this.data = d;
 }

 public String getMessage(){
   return message;
 }

 public T getData(){
   return data;
 }

}

