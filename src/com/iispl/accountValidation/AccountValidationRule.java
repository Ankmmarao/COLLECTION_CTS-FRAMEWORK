package com.iispl.accountValidation;

import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public interface AccountValidationRule {
	   public AccountValidationEnum valid(Account account);

}
