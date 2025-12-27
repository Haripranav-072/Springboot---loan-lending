package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

@RestController
@RequestMapping("/api")
public class CustomerController {
    @Autowired
    private CustomerService customservice;
    
    @PostMapping("/customers")
    public ResponseEntity<Object> customercontrolp(@RequestBody Customer customer){
        try{
            Customer cusrom = customservice.customerservicep(customer);
            return ResponseEntity.status(HttpStatus.CREATED).body(cusrom);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
       
    }
    @GetMapping("/customers")
    public List<Customer> customercontrolgetall(){
        return customservice.customerservicegetall();
    }
    @GetMapping("/customers/{customerId}")
    public Optional<Customer> customercontrolfindbyid(@PathVariable int customerId){
        return customservice.customerservicegetById(customerId);
    }
    @DeleteMapping("/customers/{customerId}")
    public String delcontrol(@PathVariable int customerId){
        customservice.deletebyid(customerId);
        return "Deleted Successfully";
    }

   @GetMapping("/customers/page/{page}/{size}")
   public ResponseEntity<Page<Customer>> pagecustomer(@PathVariable int page, @PathVariable int size){
    return ResponseEntity.ok(customservice.pagecustomer(page, size));
   }
    @PutMapping("/customers/{customerId}")
    public ResponseEntity<Customer> updatecustomer(@PathVariable int customerId, @RequestBody Customer c){
        try{
            Customer cs = customservice.updateCustomer(customerId, c);
            return ResponseEntity.status(HttpStatus.OK).body(cs);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/customers/creditScore/{creditScore}")
    public ResponseEntity<?> findbycs(@PathVariable Double creditScore){
        try{
            List<Customer> c = customservice.getbycreditScore(creditScore);
            if(c==null || c.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No customers found with credit score >= " + creditScore);
            }
            return ResponseEntity.ok(c);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/customers/email/{email}")
    public ResponseEntity<?> findbye(@PathVariable String email){
        try{
            List<Customer> c = customservice.getbyemail(email);
            if(c==null || c.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found with email: " + email);
            }
            return ResponseEntity.status(HttpStatus.OK).body(c);
        }
            catch(Exception e){
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        
    }
}