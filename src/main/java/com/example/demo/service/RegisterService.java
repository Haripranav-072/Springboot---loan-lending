// package com.example.demo.service;

// import java.util.*;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import com.example.demo.entity.User;
// import com.example.demo.repository.userRepository;
// import org.springframework.data.domain.*;

// @Service
// public class RegisterService {

//     @Autowired
//     private userRepository userRepo;

//     // ✅ POST
//     public User register(User user) {
//         return userRepo.save(user);
//     }

//     // ✅ DELETE
//     public void deletebyid(Long id) {
//         userRepo.deleteById(id);
//     }

//     // ✅ GET ALL
//     public List<User> findall() {
//         return userRepo.findAll();
//     }

//     // ✅ GET BY ID
//     public Optional<User> finbyid(Long id) {
//         return userRepo.findById(id);
//     }

//     // ✅ PAGINATION
//     public Page<User> getUsersWithpagination(int page, int size, String sortBy, String direction) {
//         Sort sort = direction.equalsIgnoreCase("desc")
//                 ? Sort.by(sortBy).descending()
//                 : Sort.by(sortBy).ascending();

//         PageRequest pageable = PageRequest.of(page, size, sort);
//         return userRepo.findAll(pageable);
//     }

//     // ✅ EMAIL + PASSWORD LOGIN
//     public User loginUser(String email, String password) {
//         return userRepo.login(email, password)
//                 .orElseThrow(() -> new RuntimeException("Invalid credentials"));
//     }

//     // ✅ USERS WITH USERNAME
//     public List<User> returnuserwithname() {
//         return userRepo.finduserwithname();
//     }

//     // ✅ USERNAME + PASSWORD AUTHENTICATION
//     public boolean authenticateByUsername(String username, String password) {
//         Optional<User> user = userRepo.findByUsername(username);
//         return user.isPresent() && user.get().getPassword().equals(password);
//     }

//     // ✅ EMAIL + PASSWORD AUTHENTICATION (ADDITIONAL)
//     public boolean authenticateByEmail(String email, String password) {
//         return userRepo.login(email, password).isPresent();
//     }
// }


//     //page -->list of pages,total pages,total record , current page number ,first and last page info
//     //int page --> the page usually starts with 0
//     //size is number of records 
//     //pagerequest will say which page to fetch and how many records per page
   



// //Application starts --> @SpringApplication -->Components scan --> @service detected --> @restcontroller 
// //->@autowired -->API request -->@controller






