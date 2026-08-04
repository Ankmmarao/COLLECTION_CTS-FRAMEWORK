package com.iipl.validation;

import com.iispl.enums.ChequeValidationEnum;
import com.iispl.model.Cheque;

public class ChequeNumberValidation implements ChequeValidationRule{

	@Override
	public ChequeValidationEnum valid(Cheque cheque) {
		// TODO Auto-generated method stub
		
		if(cheque.getChequeNumber()==null) {
			return ChequeValidationEnum.INVALID_CHEQUE_NUMBER;
		}
		return ChequeValidationEnum.VALIDATION_SUCCESS;
	}
      
}
