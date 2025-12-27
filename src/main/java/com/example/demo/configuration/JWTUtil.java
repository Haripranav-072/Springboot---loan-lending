// package com.example.demo.configuration;
// import io.jsonwebtoken.Jwts;//main entry of your jwt
// import io.jsonwebtoken.SignatureAlgorithm;//crytographic algorithm used to sign the jwt token
// import io.jsonwebtoken.security.Keys;
// import org.springframework.stereotype.*;
// import java.util.Date;

// @Component
// public class JWTUtil {
//     private final String SECRET="mysecretkeymysecretkeymysecretkey";/
//     public String generateToken(String username){
//         return Jwts.builder()//creates token building
//         .setSubject(username)//identifies the user
//         .setIssuesAt(new Date())//token creation timestamp
//         .setExppiration(new Date(System.currentTimeMillis()+1000*60*10))//
//         .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()),SignatureAlgorithm.HS256)
//         .compact();//convert JWT to url safe string 
//     }
// }
