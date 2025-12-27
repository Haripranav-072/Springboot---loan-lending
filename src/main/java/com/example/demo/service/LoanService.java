package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Loan;
import com.example.demo.repository.LoanRepo;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {
    @Autowired
    private LoanRepo loanrep;

    public Loan loanservicepost(Loan loan){
        return loanrep.save(loan);
    }
    public List<Loan> loanservicegetall(){
        return loanrep.findAll();
    }
    public Optional<Loan> loanservicegetByid(int loanId){
        return loanrep.findById(loanId);
    }
    public Loan updateloan(int loanId, Loan l){
        l.setLoanId(loanId);
        return loanrep.save(l);
    }
    public List<Loan> getbyloan(String status){
       return loanrep.findByStatus(status);
    }

}
