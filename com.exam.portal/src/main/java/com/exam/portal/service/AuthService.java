package com.exam.portal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exam.portal.entity.Student;
import com.exam.portal.repository.StudentRepo;

@Service
public class AuthService {

 @Autowired
 private StudentRepo repo;

 public Student login(String email, String pass){

   Student s = repo.findByEmail(email);

   if(s != null && s.getPassword().equals(pass)){
     return s;
   }

   throw new RuntimeException("Invalid Email or Password");
 }

}
