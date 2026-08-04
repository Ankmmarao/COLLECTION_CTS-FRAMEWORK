package com.iispl.service;

import java.math.BigDecimal;

import com.iispl.model.Account;

public interface AccountService {
	   
    void searchAccount(String accountNumber);
    
    void updateBalance(String accountNumber, BigDecimal newBalance);
    
    void deleteAccount(String accountNumber);
    
    void displayAllAccounts();
}