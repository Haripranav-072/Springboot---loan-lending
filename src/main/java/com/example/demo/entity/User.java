// // package com.example.demo.entity;

// // import jakarta.persistence.*;

// // @Entity
// // //Java class which represents your table in your database
// // //This annotation tell that your class is jpa entity

// // @Table(name="users")
// // //maps this class to table name users
// // //table name default to user if you dont mention a name
// // public class User {
// //     @Id//primary key
// //     @GeneratedValue(strategy = GenerationType.IDENTITY)
// //     //java class to connect database, table for table in database automatic increment generation is generated value
// //     private long id;

// //     private String name;
// //     private String email;

// //     //constructor
// //     public User(String name,String email){
// //         this.name=name;
// //         this.email=email;
// //         //User u = new User("hp","hp@gmail.com")
// //     }
// //     //getters and setter for safe expose
// //     public String getName(){
// //         return name;
// //     }
// //     public void setName(String name){
// //         this.name=name;
// //     }
// //     public String getEmail(){
// //         return email;
// //     }
// //     public void setEmail(String email){
// //         this.email=email;
// //     }
// // }
// //  //create table users(
// // // id Primary key auto_increment,
// // // name varchar(200),
// // // email varchar(200);
// // // )    //this is table createed by this entity



// package com.example.demo.entity;

// import jakarta.persistence.*;

// @Entity
// @Table(name = "users")
// public class User {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     // ❌ @OneToOne removed (invalid for String)
//     @Column(unique = true, nullable = false)
//     private String username;

//     private String password;

//     @Column(unique = true)
//     private String email;

//     public User() {}

//     public User(String username, String password, String email) {
//         this.username = username;
//         this.password = password;
//         this.email = email;
//     }

//     public Long getId() {
//         return id;
//     }

//     public String getUsername() {
//         return username;
//     }

//     public void setUsername(String username) {
//         this.username = username;
//     }

//     public String getPassword() {
//         return password;
//     }
 
//     public void setPassword(String password) {
//         this.password = password;
//     }
 
//     public String getEmail() {
//         return email;
//     }
 
//     public void setEmail(String email) {
//         this.email = email;
//     }
// }

// //one to one 
// //--> one student one id 

package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    public User() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
}
