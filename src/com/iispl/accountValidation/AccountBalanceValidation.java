package com.iispl.accountValidation;

import java.math.BigDecimal;

import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public class AccountBalanceValidation implements AccountValidationRule {

	@Override
	public AccountValidationEnum valid(Account account) {
		// TODO Auto-generated method stub
		if(!isAccountBalancePresent(account.getAccountBalance())) {
			return AccountValidationEnum.INVALID_ACCOUNT_BALANCE;
		}
		if(!isAccountBalanceNonNegative(account.getAccountBalance())) {
			return AccountValidationEnum.ACCOUNT_BALANCE_IS_NEGATIVE;
		}
		return AccountValidationEnum.VALIDATION_SUCCESS;
	}

	private boolean isAccountBalanceNonNegative(BigDecimal accountBalance) {
		// TODO Auto-generated method stub
		return accountBalance.compareTo(BigDecimal.ZERO) >= 0;
	}

	private boolean isAccountBalancePresent(BigDecimal accountBalance) {
		// TODO Auto-generated method stub
		return accountBalance != null;
	}

}
