package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int loanId;
    private Double loanAmount;
    private Double interestRate;
    private Integer tenureMonths;
    private String status;
    @ManyToOne
    private Customer customer;
    @ManyToOne
    private LoanType loanType;
    
   
    public int getLoanId(){
        return loanId;
    }
    public void setLoanId(int loanId){
        this.loanId=loanId;
    }
    public Double getLoanAmount(){
        return loanAmount;
    }
    public void setLoanAmount(Double loanAmount){
        this.loanAmount=loanAmount;
    }
    public Double getInterestRate(){
        return interestRate;
    }
    public void setInterestRate(Double interestRate){
        this.interestRate=interestRate;
    }
    public Integer getTenureMonths(){
        return tenureMonths;
    }
    public void setTenureMonths(Integer tenureMonths){
        this.tenureMonths=tenureMonths;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }

    public Customer getCustomer(){
        return customer;
    }
    public void setCustomer(Customer customer){
        this.customer=customer;
    }
    public LoanType getLoanType(){
        return loanType;
    }
    public void setLoanType(LoanType loanType){
        this.loanType=loanType;
    }
    public Loan(){
        
    }
}
