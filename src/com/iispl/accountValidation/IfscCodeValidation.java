package com.iispl.accountValidation;

import com.iispl.enums.AccountStatus;
import com.iispl.enums.AccountValidationEnum;
import com.iispl.model.Account;

public class IfscCodeValidation implements AccountValidationRule {

	@Override
	public AccountValidationEnum valid(Account account) {
		
		if(!isIfscCode(account.getIfscCode())) {
			return AccountValidationEnum.INVALID_IFSC_CODE;
		}
    	    if(!isIfscCodeLengthValid(account.getIfscCode())) {
    		return AccountValidationEnum.INVALID_IFSC_CODE;
    	}
        return AccountValidationEnum.VALIDATION_SUCCESS;

	}

	private boolean isIfscCode(String ifscCode) {
		return ifscCode != null && !ifscCode.trim().isEmpty();
	}

	private boolean isIfscCodeLengthValid(String ifscCode) {
		
		return ifscCode.length()==11;
	}
}
