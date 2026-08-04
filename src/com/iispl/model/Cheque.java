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
    private LocalDate presentedDate;
    private ChequeStatus chequeStatus;
    public Cheque(String chequeNumber, BigDecimal chequeAmount, LocalDate chequeDate, String accountNumber,
			String presentingBankName, LocalDate presentedDate, ChequeStatus chequeStatus) {
		super();
		this.chequeNumber = chequeNumber;
		this.chequeAmount = chequeAmount;
		this.chequeDate = chequeDate;
		this.accountNumber = accountNumber;
		this.presentingBankName = presentingBankName;
		this.presentedDate = presentedDate;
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
	public LocalDate getPresentedDate() {
		return presentedDate;
	}
	public void setPresentedDate(LocalDate presentedDate) {
		this.presentedDate = presentedDate;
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
				+ ", accountNumber=" + accountNumber + ", presentingBankName=" + presentingBankName + ", presentedDate="
				+ presentedDate + ", chequeStatus=" + chequeStatus + "]";
	}


	
    
    
    
    
}
