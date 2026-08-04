package com.iipl.validation;

import com.iispl.enums.ChequeValidationEnum;
import com.iispl.model.Cheque;

public class ChequeDateValidation implements ChequeValidationRule {

	@Override
	public ChequeValidationEnum valid(Cheque cheque) {
		// TODO Auto-generated method stub
		if(cheque.getChequeDate().isBefore(cheque.getPresentedDate())) {
			return ChequeValidationEnum.POST_DATE_EXPIRED; 
		}
		return ChequeValidationEnum.VALIDATION_SUCCESS;
	}

}
