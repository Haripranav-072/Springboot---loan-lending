package com.example.demo.entity;

import jakarta.persistence.*;


@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;
    private String customerName;
    private String email;
    private Double creditScore;
    private String phone;
    private String address;

    public Integer getCustomerId(){
        return customerId;
    }
    public void setCustomerId(Integer customerId){
        this.customerId=customerId;
    }
    public String getCustomerName(){
        return customerName;
    }
    
    public Double getCreditScore() {
        return creditScore;
    }
    public void setCreditScore(Double creditScore) {
        this.creditScore = creditScore;
    }
    public void setCustomerName(String customerName){
        this.customerName=customerName;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getPhone(){
        return phone;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }
    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address=address;
    }

    public Customer(){
        
    }
    public Customer(Integer customerId, String customerName, String email, Double creditScore, String phone,
            String address) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.creditScore = creditScore;
        this.phone = phone;
        this.address = address;
    }
    
}
