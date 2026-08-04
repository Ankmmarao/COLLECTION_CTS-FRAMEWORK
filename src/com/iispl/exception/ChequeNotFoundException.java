package com.iispl.exception;

public class ChequeNotFoundException  extends RuntimeException{
	public ChequeNotFoundException(){
		super("Cheque Not Found Exception");
	}
}
