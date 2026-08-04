package com.iispl.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.iispl.model.Account;
import com.iispl.repository.AccountRepository;
import com.iispl.accountValidation.*;
import com.iispl.exception.AccountNotFoundException;
import com.iispl.exception.InvalidBalanceException;

public class AccountServiceIMPL implements AccountService {

	@Override
	public void searchAccount(String accountNumber) {
		// TODO Auto-generated method stub
		Account account = AccountRepository.searchAccount(accountNumber);
		if(account == null) {
			throw new AccountNotFoundException();
		}else {
			System.out.println("Account Number : " + account.getAccountNumber()+"\n"+
					"Balance        : " + account.getAccountBalance()+"\n"+
					"Status         : " + account.getAccountStatus()+"\n"+
					"Branch Name    : "+account.getBranchName()+"\n"+
					"IFSC code      : "+account.getIfscCode());
         
        }
		
	}

	@Override
	public void updateBalance(String accountNumber, BigDecimal newBalance) 
			throws InvalidBalanceException, AccountNotFoundException
	{
		Account account=AccountRepository.searchAccount(accountNumber);
		if (newBalance == null || newBalance.compareTo(BigDecimal.ZERO) < 0) {
			
		    throw new InvalidBalanceException();
		}
		
		if(account==null)
		{
				throw new AccountNotFoundException();
		}
		else {
				account.setAccountBalance(newBalance);
				System.out.println("Balance updated."
						+ "New Balance is: "+newBalance);
		}
				
	}

	 @Override
	    public void deleteAccount(String accountNumber) {
	        if (accountNumber != null) {
	            AccountRepository.deleteAccount(accountNumber);
	            System.out.println("Account deleted successfully.");
	        } else {
	            System.out.println("Account not found.");
	        }
	    }
	 @Override
	    public void displayAllAccounts() {

	        for (Map.Entry<String, Account> entry : AccountRepository.getAccountMap().entrySet()) {

	            Account account = entry.getValue();

	            System.out.println("--------------------------------");
	            System.out.println("Account Number : " + account.getAccountNumber());
	            System.out.println("Balance        : " + account.getAccountBalance());
	            System.out.println("Status         : " + account.getAccountStatus());
	        }
	    }

} 