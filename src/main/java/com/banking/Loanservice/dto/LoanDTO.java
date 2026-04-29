package com.banking.Loanservice.dto;

import java.time.LocalDateTime;

public class LoanDTO {
	
	private Long id;
	private String accountNumber;
	private Double loanAmout;
	private Double intrestRate;
	private String loanType;
	private String loanStatus;
	private LocalDateTime transactionDateTime;
	
	public LoanDTO() {
	}

	public LoanDTO(Long id, String accountNumber, Double loanAmout, Double intrestRate, String loanType,
			String loanStatus, LocalDateTime transactionDateTime) {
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
