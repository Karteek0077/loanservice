package com.banking.Loanservice.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.banking.Loanservice.dto.AccountResponse;
import com.banking.Loanservice.dto.LoanDTO;
import com.banking.Loanservice.entity.Loan;
import com.banking.Loanservice.exception.AccountNotFoundException;
import com.banking.Loanservice.exception.LoanNotEligibleException;
import com.banking.Loanservice.exception.LoanNotFoundException;
import com.banking.Loanservice.repository.LoanRepository;

@Service
public class LoanService {

	@Autowired
	private LoanRepository repository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	
	private static final String Account_service_url="http://localhost:8081/api/account/number/";
	
	public LoanDTO applyLoan(LoanDTO dto) {
		
		try {	
		restTemplate.getForObject(Account_service_url+dto.getAccountNumber(), Object.class);
		}catch (Exception e) {
			throw new AccountNotFoundException("Account not found with number : "+dto.getAccountNumber());
		}
		try {
			String accountUrl=Account_service_url+dto.getAccountNumber();
			AccountResponse accountResponse=restTemplate.getForObject(accountUrl, AccountResponse.class);
			
			double minimumbalance=dto.getLoanAmout()*0.10;
			if(accountResponse.getBalance()<minimumbalance) {
				throw new LoanNotEligibleException("Not eligible for applying loan. Minimum balance required: "+minimumbalance+" Availble balance: "+accountResponse.getBalance());
			}
		}catch (LoanNotEligibleException  e) {
			throw e;
		}
		catch(Exception ex) {
			throw new AccountNotFoundException("Error checking balance :"+ex.getMessage()); 
		}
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

		List<LoanDTO> loans= repository.findByAccountNumber(accountNumber).stream()
				.map(loan->mapToDTO(loan))
				.collect(Collectors.toList());
		if(loans.isEmpty()) {
			throw new LoanNotFoundException("loan not found for accountNumber :"+ accountNumber);
		}
		return loans;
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
