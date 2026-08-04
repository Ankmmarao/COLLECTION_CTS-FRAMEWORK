package com.iispl.repository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.iispl.enums.AccountStatus;
import com.iispl.model.Account;

public class AccountRepository {

    private static Map<String, Account> accountMap = new HashMap<>();

    // Static data
    static {

        accountMap.put("1001001001",
                new Account("1001001001", new BigDecimal("50000"),
                        AccountStatus.ACTIVE, "Hyderabad", "SBIN0001234"));

        accountMap.put("1001001002",
                new Account("1001001002", new BigDecimal("75000"),
                        AccountStatus.ACTIVE, "Bangalore", "HDFC0002345"));

        accountMap.put("1001001003",
                new Account("1001001003", new BigDecimal("15000"),
                        AccountStatus.BLOCKED, "Chennai", "ICIC0003456"));

        accountMap.put("1001001004",
                new Account("1001001004", new BigDecimal("250000"),
                        AccountStatus.ACTIVE, "Mumbai", "AXIS0004567"));

        accountMap.put("1001001005",
                new Account("1001001005", new BigDecimal("10000"),
                        AccountStatus.INACTIVE, "Pune", "KKBK0005678"));

        accountMap.put("1001001006",
                new Account("1001001006", new BigDecimal("95000"),
                        AccountStatus.ACTIVE, "Delhi", "PUNB0006789"));

        accountMap.put("1001001007",
                new Account("1001001007", new BigDecimal("35000"),
                        AccountStatus.ACTIVE, "Kolkata", "UBIN0007890"));

        accountMap.put("1001001008",
                new Account("1001001008", new BigDecimal("125000"),
                        AccountStatus.ACTIVE, "Vijayawada", "CNRB0008901"));

        accountMap.put("1001001009",
                new Account("1001001009", new BigDecimal("45000"),
                        AccountStatus.ACTIVE, "Visakhapatnam", "BARB0009012"));

        accountMap.put("1001001010",
                new Account("1001001010", new BigDecimal("6000"),
                        AccountStatus.BLOCKED, "Hyderabad", "IDIB0010123"));
    }

  
    public static void addAccount(Account account) {
        accountMap.put(account.getAccountNumber(), account);
    }

   
    public static Account searchAccount(String accountNumber) {
        return accountMap.get(accountNumber);
    }

  
    public static void updateAccount(Account account) {
        accountMap.put(account.getAccountNumber(), account);
    }

  
    public static void deleteAccount(String accountNumber) {
        accountMap.remove(accountNumber);
    }

        public static Map<String, Account> getAllAccounts() {
        return accountMap;
    }
}