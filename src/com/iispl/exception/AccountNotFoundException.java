package com.iispl.exception;

public class AccountNotFoundException extends RuntimeException{
	
	public AccountNotFoundException() {
        super("Account Not Found Exception");
    }
	
}
