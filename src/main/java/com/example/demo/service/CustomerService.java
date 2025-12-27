package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepo;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepo customerrep;

    public Customer customerservicep(Customer customer){
        return customerrep.save(customer);
    }
    public List<Customer> customerservicegetall(){
        return customerrep.findAll();
    }
    public Optional<Customer> customerservicegetById(int customerId){
        return customerrep.findById(customerId);
    }
    public void deletebyid(int id){
     customerrep.deleteById(id);
    }
    public Page<Customer> pagecustomer(int page, int size){
        return customerrep.findAll(PageRequest.of(page, size));
    }
    public Customer updateCustomer(int customerId, Customer c){
        c.setCustomerId(customerId);
        return customerrep.save(c);
    }
    public List <Customer> getbycreditScore(Double creditScore){
        return customerrep.findByCreditScoreGreaterThanEqual(creditScore);  
    }
    public List<Customer> getbyemail(String email){
        return customerrep.findByEmail(email);
    }
    
}
