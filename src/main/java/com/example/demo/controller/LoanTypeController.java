package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.LoanType;
import com.example.demo.service.LoanTypeService;

@RestController
@RequestMapping("/api")
public class LoanTypeController{
    @Autowired
    private LoanTypeService ltservice;

    @PostMapping("/loantypes")
    public ResponseEntity<LoanType> loantypepost(@RequestBody LoanType loantype){
        LoanType saved=ltservice.loantpost(loantype);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping("/loantypes")
    public ResponseEntity<List<LoanType>> loantypegetall(){
        return ResponseEntity.ok(ltservice.loantgetall());
    }
    @GetMapping("/loantypes/{loanTypeId}")
    public Optional<LoanType> loantypegetbyid(@PathVariable int loanTypeId){
        return ltservice.loantgetbyId(loanTypeId);
    }
    @PutMapping("/loantypes/{loanTypeId}")
    public ResponseEntity<LoanType> loantypeupdatec(@PathVariable int loanTypeId,@RequestBody LoanType ltt){
        try{
           LoanType lttr = ltservice.updateloantype(loanTypeId,ltt);
            return ResponseEntity.status(HttpStatus.OK).body(lttr);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
