package com.iispl.accountValidation;

import com.iispl.enums.AccountStatus;
import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public class AccountStatusValidation implements AccountValidationRule {

	@Override
	public AccountValidationEnum valid(Account account) {
		// TODO Auto-generated method stub
		if(!isAccountStatusPresent(account.getAccountStatus())) {
			return AccountValidationEnum.INVALID_ACCOUNT_STATUS;
		}
		return AccountValidationEnum.VALIDATION_SUCCESS;
	}

	private boolean isAccountStatusPresent(AccountStatus accountStatus) {
		// TODO Auto-generated method stub
		return accountStatus!=null ;
	}

}
