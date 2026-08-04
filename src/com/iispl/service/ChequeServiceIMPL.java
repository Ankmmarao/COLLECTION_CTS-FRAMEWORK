package com.iispl.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.iipl.validation.ChequeAmountValidation;
import com.iipl.validation.ChequeDateValidation;
import com.iipl.validation.ChequeNumberValidation;
import com.iipl.validation.ChequeValidationRule;
import com.iispl.accountValidation.AccountBalanceValidation;
import com.iispl.accountValidation.AccountNumberValidation;
import com.iispl.accountValidation.AccountStatusValidation;
import com.iispl.accountValidation.AccountValidationRule;
import com.iispl.enums.AccountValidationEnum;
import com.iispl.enums.ChequeStatus;
import com.iispl.enums.ChequeValidationEnum;
import com.iispl.exception.AccountNotFoundException;
import com.iispl.model.Account;
import java.util.HashMap;
import java.util.Map;

import com.iispl.model.Cheque;
import com.iispl.repository.AccountRepository;
import com.iispl.repository.ChequeRepository;

public class ChequeServiceIMPL implements ChequeService {

	Map<String, Cheque> chequeListMap = ChequeRepository.getChequemap();

	Map<String, Account> accountListMap = AccountRepository.getAccountMap();

	Set<Cheque> processedCheque = new HashSet<>();
	
	Map<String, Integer> branchReportMap=new HashMap<>();

	static List<ChequeValidationRule> chequeValidations = new ArrayList<>();

	static List<AccountValidationRule> accountValidations = new ArrayList<>();

	static {

		chequeValidations.add(new ChequeNumberValidation());
		chequeValidations.add(new ChequeAmountValidation());
		chequeValidations.add(new ChequeDateValidation());

		accountValidations.add(new AccountNumberValidation());
		accountValidations.add(new AccountBalanceValidation());
		accountValidations.add(new AccountStatusValidation());

	}
	
	//processed cheque  

	@Override
	public void processedCheques() {

		for (Cheque cheque : chequeListMap.values()) {

			Account account = accountListMap.get(cheque.getAccountNumber());

			if (account == null) {
				throw new AccountNotFoundException();
			}

			boolean isValid = true;

			for (ChequeValidationRule rule : chequeValidations) {
				ChequeValidationEnum reason = rule.valid(cheque);
				if (reason != ChequeValidationEnum.VALIDATION_SUCCESS) {
					cheque.setChequeStatus(ChequeStatus.REJECTED);
					System.out.println("Cheque " + cheque.getChequeNumber() + " failed validation: " + reason);
					isValid = false;
					break;
				}
			}

			if (!isValid) {
				continue;
			}

			for (AccountValidationRule rule : accountValidations) {
				AccountValidationEnum reason = rule.valid(account);
				if (reason != AccountValidationEnum.VALIDATION_SUCCESS) {
					cheque.setChequeStatus(ChequeStatus.REJECTED);
					System.out.println("Cheque " + cheque.getChequeNumber() + " failed account validation: " + reason);
					isValid = false;
					break;
				}
			}

			if (!isValid) {
				continue;
			}

			cheque.setChequeStatus(ChequeStatus.PROCESSDED);
			processedCheque.add(cheque);
		}

	}

	@Override
	public void branchReport() {
		// TODO Auto-generated method stub
		for(Cheque cheque:processedCheque) {
			String bankName = cheque.getPresentingBankName();
			branchReportMap.put(bankName, branchReportMap.getOrDefault(bankName, 0)+1);
		}
		
		System.out.println("/-------*********----------/");
		System.out.printf("%-20s %s%n", "Bank Name", "Processed Cheques");
		for(Map.Entry<String, Integer> branch : branchReportMap.entrySet()) {
			System.out.printf("%-20s %d%n",
		            branch.getKey(),
		            branch.getValue());
		}
	}
  
}