package br.com.sccon.geotest.exception;

import java.io.Serializable;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class TransactionException extends RuntimeException implements Serializable {

	private static final long serialVersionUID = 1L;

	private HttpStatus httpStatus;

	public TransactionException(HttpStatus httpStatus) {
		this.httpStatus = httpStatus;
	}

	public static void conflict() {
		throw new TransactionException(HttpStatus.CONFLICT);
	}
	
	public static void notFound() {
		throw new TransactionException(HttpStatus.NOT_FOUND);
	}
}