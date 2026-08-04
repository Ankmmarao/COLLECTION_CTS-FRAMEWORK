package com.iispl.exception;

public class ChequeBounceException extends RuntimeException {
	
	public String getMessage(){
        return "Cheque Bounce Exception, Insufficeint funds in account ";
    }
}
