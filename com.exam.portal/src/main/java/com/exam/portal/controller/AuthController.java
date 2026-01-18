package com.exam.portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.exam.portal.entity.Student;
import com.exam.portal.payload.ApiResponse;
import com.exam.portal.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

 @Autowired
 AuthService service;

 @PostMapping("/login")
 public ApiResponse<Student> login(@RequestBody Student s){

  return new ApiResponse<>(
    "success",
    service.login(s.getEmail(), s.getPassword())
  );

 }
 
 @GetMapping("/")
 public String run() {
	  return "hello";
 }

}
