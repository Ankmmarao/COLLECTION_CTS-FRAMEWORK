package com.iispl.exception;

public class InvalidBalanceException extends RuntimeException {
	public String getMessage()
	{
		return "Invalid Balance Exception, balance cannot be negative";
	}
}
