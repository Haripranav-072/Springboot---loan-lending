package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.Loan;
import java.util.List;
import java.util.Optional;

import com.example.demo.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api")
public class LoanController {
    @Autowired
    private LoanService lservice;

    @PostMapping("/loans")
    public ResponseEntity<Loan> loancontrol(@RequestBody Loan loan){
        Loan saved = lservice.loanservicepost(loan);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
       
    }
    @GetMapping("/loans")
    public ResponseEntity<List<Loan>> loancontrolgetall(){
        return ResponseEntity.ok(lservice.loanservicegetall());
    }
    @GetMapping("/loans/{loanId}")
    public Optional<Loan> loancontrolgetbyid(@PathVariable int loanId){
        return lservice.loanservicegetByid(loanId);
    }
    @PutMapping("/loans/{loanId}")
    public ResponseEntity<Loan> updateloan(@PathVariable int loanId, @RequestBody Loan l){
        try{
            Loan lo = lservice.updateloan(loanId, l);
            return ResponseEntity.status(HttpStatus.OK).body(lo);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/loans/status/{status}")
    public ResponseEntity<?> getloanbystatus(@PathVariable String status){
        try{
            List<Loan> loan = lservice.getbyloan(status);
            if(loan==null || loan.isEmpty()){
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No loans found with status: " + status);
            }
            return ResponseEntity.status(HttpStatus.OK).body(loan);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
}
