package com.banking.Loanservice.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(LoanNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleLoanNotFoundException(LoanNotFoundException exception){
	ErrorResponse response=new ErrorResponse(
			HttpStatus.NOT_FOUND.value(), exception.getMessage(), LocalDateTime.now());
	return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(LoanNotEligibleException.class)
	public ResponseEntity<ErrorResponse> handleLoanNotEligibleException(LoanNotEligibleException exception){
	ErrorResponse response=new ErrorResponse(
			HttpStatus.BAD_REQUEST.value(), exception.getMessage(), LocalDateTime.now());
	return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(AccountNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleAccountServiceException(AccountNotFoundException exception){
	ErrorResponse response=new ErrorResponse(
			HttpStatus.NOT_FOUND.value(), exception.getMessage(), LocalDateTime.now());
	return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Something went wrong: " + ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
