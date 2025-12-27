// package com.example.demo.repository;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;
// import java.util.*;
// import com.example.demo.entity.User;

// public interface userRepository extends JpaRepository<User, Long> {

//     // ✅ username based
//     Optional<User> findByUsername(String username);

//     // ✅ email + password authentication
//     @Query("SELECT u FROM User u WHERE u.email = :email AND u.password = :password")
//     Optional<User> login(@Param("email") String email,
//                          @Param("password") String password);

//     // ✅ users having username
//     @Query("SELECT u FROM User u WHERE u.username IS NOT NULL")
//     List<User> finduserwithname();
// }





// //findAll() --> pagination and sorting -->slection
// //save(prodicts) -->insert
// //findbyId() --> select by id
// //deletebyid(id)-->delete by id

// //List<Products> findbyPriceLessThan(String price)  ---> select * from product where price=?
// //Product findByName(Stirng name)


// //combine conditions -->and,or -->findByCategoryAndAvailable(args)
// //comparisions -->greaterThan , Lessthan, Between -->findBypriceGreaterThan(args)
// //textmatxhing ->Containing,startswith, Endswith, ignorecase-->findByname(args)
// //sorting -->OrderBy --> findByCategoryorderByPrice(args), findByCategoryOrderby
// //countBy,deleteBy

package com.example.demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
