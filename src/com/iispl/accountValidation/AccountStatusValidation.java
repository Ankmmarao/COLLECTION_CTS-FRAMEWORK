package com.iispl.accountValidation;

import com.iispl.enums.AccountStatus;
import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public class AccountStatusValidation implements AccountValidationRule {

	@Override
	public AccountValidationEnum valid(Account account) {
		if(!isAccountStatusPresent(account.getAccountStatus())) {
			return AccountValidationEnum.INVALID_ACCOUNT_STATUS;
		}
		else if(account.getAccountStatus()==AccountStatus.BLOCKED)
		{
			return AccountValidationEnum.ACCOUNT_BLOCKED;
		}
		else if(account.getAccountStatus()==AccountStatus.INACTIVE ) {
			return AccountValidationEnum.ACCOUNT_INACTIVE;
		}

		return AccountValidationEnum.VALIDATION_SUCCESS;
	}

	private boolean isAccountStatusPresent(AccountStatus accountStatus) {
		return accountStatus!=null ;

	}

}
