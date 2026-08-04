package com.iispl.service;

import java.math.BigDecimal;

public interface ChequeService {
    
    void searchAccount(String accountNumber);
    
    void updateBalance(String accountNumber, BigDecimal newBalance);
    
    void deleteAccount(String accountNumber);
    
    void displayAllAccounts();
       
}
