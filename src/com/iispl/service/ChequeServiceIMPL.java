package com.iispl.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import com.iipl.validation.*;
import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.AccountRepository;
import com.iispl.repository.ChequeRepository;

public class ChequeServiceIMPL implements ChequeService {
    Map<String, Cheque> chequeMap = ChequeRepository.getChequemap();
    Map<String,Account> accountMap=AccountRepository.getAllAccounts();
    HashSet<Cheque> processedCheque=new HashSet<>();
    TreeSet<Cheque> priorityCheque=new TreeSet<>();
    HashMap<String,Integer> branchReports=new HashMap<>();
    List<ChequeValidationRule> validations=new ArrayList<>();
	@Override
	public void getAllCheques() {


	    for (Cheque cheque : chequeMap.values()) {
	        System.out.println(cheque);
	    }
	}
	
	public void processedCheques() {
		
		
		validations.add(new ChequeNumberValidation());
		validations.add(new ChequeDateValidation());
		   
		
	}

	@Override
	public void searchCheque(String chequeNumber) {
		processedCheque.forEach(cheque ->{
			if(cheque.equals(chequeNumber))
			{
				System.out.println(cheque.toString());
			}
		});
		
		
	}

	@Override
	public void deleteCheque(String ChequeNumber) {
		// TODO Auto-generated method stub
		
		
		
		
		
		
	}
	

}
