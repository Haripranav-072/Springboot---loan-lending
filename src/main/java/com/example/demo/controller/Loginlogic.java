// package com.example.demo.controller;

// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// @RestController
// @RequestMapping("/login")
// public class Loginlogic {
//     @GetMapping("/")
//     public String login(@RequestParam String username,@RequestParam String password){
//         //return "Hello all";
//         boolean isValid = validateLogin(username,password);
//         if(isValid){
//             return "Login Successfull";
        
//         }
//         else{
//             return "Login unsuccessfull";
//         }
         
//     }
//     //Login service
//     private boolean validateLogin(String username,String password){
//         String uname="admin";
//         String pass="1234";
//         return username.equals(uname) && password.equals(pass);
//     }
// }
