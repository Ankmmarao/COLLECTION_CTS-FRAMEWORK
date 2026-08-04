package com.iispl.exception;

public class AccountNotFoundException extends RuntimeException{
	//Account not found exception
	public AccountNotFoundException() {
        super("Account Not Found Exception");
    }
	
}
