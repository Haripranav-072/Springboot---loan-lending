package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.example.demo.entity.LoanType;
import com.example.demo.repository.LoanTypeRepo;

@Service
public class LoanTypeService {
    @Autowired
    private LoanTypeRepo loantrep;

    public LoanType loantpost( LoanType loantype){
        return loantrep.save(loantype);
    }
    public List<LoanType> loantgetall(){
        return loantrep.findAll();
    }
    public Optional<LoanType> loantgetbyId(int loanTypeId){
        return loantrep.findById(loanTypeId);
    }
    public LoanType updateloantype(int loanTypeId, LoanType lt){
        lt.setLoanTypeId(loanTypeId);
        return loantrep.save(lt);
    }
}
