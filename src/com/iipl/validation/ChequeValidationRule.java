package com.iipl.validation;

import com.iispl.enums.ChequeValidationEnum;
import com.iispl.model.Cheque;

public interface ChequeValidationRule {
	
   public ChequeValidationEnum valid(Cheque cheque);
   
}
