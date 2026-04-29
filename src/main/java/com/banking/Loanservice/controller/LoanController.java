package com.banking.Loanservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.Loanservice.dto.LoanDTO;
import com.banking.Loanservice.service.LoanService;

@RestController
@RequestMapping("api/loans")
public class LoanController {
	
	@Autowired
	private LoanService service;
	
	@PostMapping
	public ResponseEntity<LoanDTO> applyloan(@RequestBody LoanDTO dto){
		return ResponseEntity.ok(service.applyLoan(dto));	
	}
	
	@GetMapping("/{accountNumber}")
	public ResponseEntity<List<LoanDTO>> getLoanByAccount(@PathVariable String accountNumber){
		return ResponseEntity.ok(service.getLoanByAccount(accountNumber));
		
	}
	
	@PutMapping("/approve/{id}")
	public ResponseEntity<LoanDTO> approveLoan(@PathVariable Long id){
		return ResponseEntity.ok(service.approveLoan(id));
		
	}
	
	@PutMapping("/reject/{id}")
	public ResponseEntity<LoanDTO> rejectLoan(@PathVariable Long id){
		return ResponseEntity.ok(service.rejectLoan(id));
		
	}

}
