package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.ChequeStatus;

public class Cheque {
	private String chequeNumber;
    private BigDecimal chequeAmount;
    private LocalDate chequeDate;
    private String accountNumber;
    private String presentingBankName;
    
    private ChequeStatus chequeStatus;

	public Cheque(String chequeNumber, BigDecimal chequeAmount, LocalDate chequeDate, String accountNumber,
			String presentingBankName) {
		super();
		this.chequeNumber = chequeNumber;
		this.chequeAmount = chequeAmount;
		this.chequeDate = chequeDate;
		this.accountNumber = accountNumber;
		this.presentingBankName = presentingBankName;
		this.chequeStatus = chequeStatus;
	}

	public String getChequeNumber() {
		return chequeNumber;
	}

	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}

	public BigDecimal getChequeAmount() {
		return chequeAmount;
	}

	public void setChequeAmount(BigDecimal chequeAmount) {
		this.chequeAmount = chequeAmount;
	}

	public LocalDate getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(LocalDate chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getPresentingBankName() {
		return presentingBankName;
	}

	public void setPresentingBankName(String presentingBankName) {
		this.presentingBankName = presentingBankName;
	}

	public ChequeStatus getChequeStatus() {
		return chequeStatus;
	}

	public void setChequeStatus(ChequeStatus chequeStatus) {
		this.chequeStatus = chequeStatus;
	}

	@Override
	public String toString() {
		return "Cheque [chequeNumber=" + chequeNumber + ", chequeAmount=" + chequeAmount + ", chequeDate=" + chequeDate
				+ ", accountNumber=" + accountNumber + ", presentingBankName=" + presentingBankName + ", chequeStatus="
				+ chequeStatus + "]";
	}
    
    
    
    
}
