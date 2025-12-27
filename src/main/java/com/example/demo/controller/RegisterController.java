// // /regiter path -->register 
// package com.example.demo.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.web.bind.annotation.*;

// import com.example.demo.dto.LoginRequest;
// import com.example.demo.entity.User;
// import com.example.demo.service.RegisterService;
// import java.util.*;

// @RestController
// @RequestMapping("/register")
// public class RegisterController {

//     @Autowired
//     private RegisterService rService;

    
//     @PostMapping
//     public User register(@RequestBody User user) {
//         return rService.register(user);
//     }

    
//     @DeleteMapping("/{id}")
//     public String delete(@PathVariable Long id) {
//         rService.deletebyid(id);
//         return "Delete successfully";
//     }

    
//     @GetMapping
//     public List<User> getAllUsers() {
//         return rService.findall();
//     }

    
//     @GetMapping("/{id}")
//     public Optional<User> getUserById(@PathVariable Long id) {
//         return rService.finbyid(id);
//     }

   
//     @GetMapping("/page")
//     public Page<User> getuserbypage(
//             @RequestParam int page,
//             @RequestParam int size,
//             @RequestParam String sortBy,
//             @RequestParam String direction) {
//         return rService.getUsersWithpagination(page, size, sortBy, direction);
//     }

    
//     @GetMapping("/with-username")
//     public List<User> getUsersWithUsername() {
//         return rService.returnuserwithname();
//     }

    
//     @PostMapping("/login")
//     public String login(@RequestBody LoginRequest request) {
//         boolean isValid = rService.authenticateByEmail(
//                 request.getEmail(),
//                 request.getPassword()
//         );
//         return isValid ? "Successful" : "Unsuccessful";
//     }
// }
