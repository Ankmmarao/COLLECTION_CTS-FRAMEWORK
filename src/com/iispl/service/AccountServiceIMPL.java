package com.iispl.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.iispl.model.Account;
import com.iispl.repository.AccountRepository;
import com.iispl.accountValidation.*;
import com.iispl.exception.AccountNotFoundException;

public class AccountServiceIMPL implements AccountService {

    private static List<AccountValidationRule> validations = new ArrayList<>();

    static {
        validations.add(new AccountNumberValidation());
        validations.add(new AccountStatusValidation());
        validations.add(new AccountBalanceValidation());
    }

    public static List<AccountValidationRule> getValidations() {
        return validations;
    }

    @Override
    public void searchAccount(String accountNumber) {

        Account account = AccountRepository.searchAccount(accountNumber);

        if (account != null) {

            System.out.println("Account Number : " + account.getAccountNumber());
            System.out.println("Balance        : " + account.getAccountBalance());
            System.out.println("Status         : " + account.getAccountStatus());

        } else {
        	
            throw new AccountNotFoundException();
        }
    }

    @Override
    public void updateBalance(String accountNumber, BigDecimal newBalance) {

        Account account = AccountRepository.searchAccount(accountNumber);

        if (account != null) {
            account.setAccountBalance(newBalance);
            System.out.println("Balance updated successfully.");
        } else {
            throw new AccountNotFoundException();

        }
    }

    @Override
    public void deleteAccount(String accountNumber) {

        Account account = AccountRepository.searchAccount(accountNumber);

        if (account != null) {
            AccountRepository.deleteAccount(accountNumber);
            System.out.println("Account deleted successfully.");
        } else {
            throw new AccountNotFoundException();

        }
    }

    @Override
    public void displayAllAccounts() {

        for (Map.Entry<String, Account> entry : AccountRepository.getAllAccounts().entrySet()) {

            Account account = entry.getValue();

            System.out.println("--------------------------------");
            System.out.println("Account Number : " + account.getAccountNumber());
            System.out.println("Balance        : " + account.getAccountBalance());
            System.out.println("Status         : " + account.getAccountStatus());
        }
    }
}