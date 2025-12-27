// package com.example.demo.configuration;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;

// @Configuration//this s spring configuration bean
// public class SecurityConfig {
//     @Bean//this tells spring to create and manage this object for me 
//     public PasswordEncoder passwordEncoder(){
//         return new BCryptPasswordEncoder();
//         //default length is 10
//     }
// }
// // //parwordencode(interface) --> encode(),matches()-->interface which defines the 
// // //one-way hash
// // //salted
// // //slows down brute force attacks
// // //used by google, banks and spring security
// // //salting-->
// // //password ="admin1234"
// // //salt ="@34d&"
// // //hash=Bcrypt(password+salt)

package com.example.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
