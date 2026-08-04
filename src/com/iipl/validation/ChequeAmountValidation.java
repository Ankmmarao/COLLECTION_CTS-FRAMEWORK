package com.iipl.validation;

import java.math.BigDecimal;

import com.iispl.enums.ChequeValidationEnum;
import com.iispl.model.Cheque;

public class ChequeAmountValidation implements ChequeValidationRule {

	@Override
	public ChequeValidationEnum valid(Cheque cheque) {
		// TODO Auto-generated method stub
		
		if(cheque.getChequeAmount().compareTo(BigDecimal.ZERO)<=0) {
		    return ChequeValidationEnum.INVALID_AMOUNT;
		}
		return ChequeValidationEnum.VALIDATION_SUCCESS;
	}

}
