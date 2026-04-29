package com.banking.Loanservice.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.banking.Loanservice.dto.LoanDTO;
import com.banking.Loanservice.entity.Loan;
import com.banking.Loanservice.repository.LoanRepository;

@Service
public class LoanService {

	@Autowired
	private LoanRepository repository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	
	private static final String Account_service_url="http://localhost:8081/api/account/number/";
	
	public LoanDTO applyLoan(LoanDTO dto) {
		
		restTemplate.getForObject(Account_service_url+dto.getAccountNumber(), Object.class);
		
		Loan loan =new Loan();

		loan.setAccountNumber(dto.getAccountNumber());
		loan.setLoanAmout(dto.getLoanAmout());
		loan.setIntrestRate(dto.getIntrestRate());
		loan.setLoanType(dto.getLoanType());
		loan.setLoanStatus("Pending");
		loan.setTransactionDateTime(LocalDateTime.now());
		
		Loan saved=repository.save(loan);
		return mapToDTO(saved) ;
	}

	
	public LoanDTO approveLoan(Long id) {
		Loan loan=repository.findById(id).orElseThrow(()->new RuntimeException("loan not found"));
		loan.setLoanStatus("Approved");
		Loan saved=repository.save(loan);
		return mapToDTO(saved);
	}

	public LoanDTO rejectLoan(Long id) {
		Loan loan=repository.findById(id).orElseThrow(()->new RuntimeException("loan found"));
		loan.setLoanStatus("Rejected");
		Loan saved=repository.save(loan);
		return mapToDTO(saved);
	}

	public List<LoanDTO> getLoanByAccount(String accountNumber) {

		return repository.findByAccountNumber(accountNumber).stream()
				.map(loan->mapToDTO(loan))
				.collect(Collectors.toList());
	}

	private LoanDTO mapToDTO(Loan loan) {
		LoanDTO dto=new LoanDTO();
		dto.setId(loan.getId());
		dto.setAccountNumber(loan.getAccountNumber());
		dto.setLoanAmout(loan.getLoanAmout());
		dto.setIntrestRate(loan.getIntrestRate());
		dto.setLoanType(loan.getLoanType());
		dto.setLoanStatus(loan.getLoanStatus());
		dto.setTransactionDateTime(loan.getTransactionDateTime());
		return dto;
		
	}
}
