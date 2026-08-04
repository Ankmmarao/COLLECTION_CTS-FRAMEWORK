package com.iispl.exception;

public class AccountNotFoundException extends RuntimeException{
	
	public String getMessage() {
        return "Account Not Found Exception";
    }
	
}
