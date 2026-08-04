package com.iispl.accountValidation;

import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public class BranchValidation  implements AccountValidationRule {

	@Override
	public AccountValidationEnum valid(Account account) {
		if(account.getBranchName().equals(null))
		{
			return AccountValidationEnum.INVALID_BRANCH_NAME;
		}
		return AccountValidationEnum.VALIDATION_SUCCESS;
	}

}
