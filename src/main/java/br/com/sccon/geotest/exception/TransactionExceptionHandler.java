package br.com.sccon.geotest.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TransactionExceptionHandler {

	@ExceptionHandler(TransactionException.class)
	public final ResponseEntity<?> handleAllExceptions(TransactionException transactionException) {
		return new ResponseEntity<TransactionException>(transactionException.getHttpStatus());
	}
}