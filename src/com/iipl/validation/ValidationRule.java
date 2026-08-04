package com.iipl.validation;

import com.iispl.enums.ChequeValidationEnum;
import com.iispl.model.Cheque;

public interface ValidationRule {
   public ChequeValidationEnum valid(Cheque cheque);
}
