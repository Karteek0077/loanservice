package com.banking.Loanservice.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "")
public class Loan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String accountNumber;
	private Double loanAmout;
	private Double intrestRate;
	private String loanType;
	private String loanStatus;
	private LocalDateTime transactionDateTime;
	
	public Loan() {
		
	}

	public Loan(Long id, String accountNumber, Double loanAmout, Double intrestRate, String loanType, String loanStatus,
			LocalDateTime transactionDateTime) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.loanAmout = loanAmout;
		this.intrestRate = intrestRate;
		this.loanType = loanType;
		this.loanStatus = loanStatus;
		this.transactionDateTime = transactionDateTime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public Double getLoanAmout() {
		return loanAmout;
	}

	public void setLoanAmout(Double loanAmout) {
		this.loanAmout = loanAmout;
	}

	public Double getIntrestRate() {
		return intrestRate;
	}

	public void setIntrestRate(Double intrestRate) {
		this.intrestRate = intrestRate;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public String getLoanStatus() {
		return loanStatus;
	}

	public void setLoanStatus(String loanStatus) {
		this.loanStatus = loanStatus;
	}

	public LocalDateTime getTransactionDateTime() {
		return transactionDateTime;
	}

	public void setTransactionDateTime(LocalDateTime transactionDateTime) {
		this.transactionDateTime = transactionDateTime;
	}
	
}
