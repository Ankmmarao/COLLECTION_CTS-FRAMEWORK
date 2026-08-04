package com.iispl.accountValidation;

import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public class AccountNumberValidation implements AccountValidationRule {

	@Override
	public AccountValidationEnum valid(Account account) {
		// TODO Auto-generated method stub
		if(!isAccountNumberPresent(account.getAccountNumber())) {
    		return AccountValidationEnum.INVALID_ACCOUNT_NUMBER;
    	}
    	    if(!isAccountNumberLengthValid(account.getAccountNumber())) {
    		return AccountValidationEnum.INVALID_ACCOUNT_NUMBER_LENGTH;
    		
    	}
        return AccountValidationEnum.VALIDATION_SUCCESS;

	}

	private boolean isAccountNumberLengthValid(String accountNumber) {
		
		return accountNumber.length()==10;
	}

	private boolean isAccountNumberPresent(String accountNumber) {
		
		return accountNumber!=null && !accountNumber.trim().isEmpty();
	}

}
