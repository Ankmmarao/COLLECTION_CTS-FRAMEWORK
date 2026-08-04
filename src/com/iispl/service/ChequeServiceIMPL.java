package com.iispl.service;

import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.AccountRepository;
import com.iispl.repository.ChequeRepository;

public class ChequeServiceIMPL implements ChequeService {
    Map<String, Cheque> chequeMap = ChequeRepository.getChequemap();
    Map<String,Account> accountMap=AccountRepository.getAccountMap();
    HashSet<Cheque> processedCheque=new HashSet<>();
    TreeSet<Cheque> priorityCheque=new TreeSet<>();
	@Override
	public void getAllCheques() {


	    for (Cheque cheque : chequeMap.values()) {
	        System.out.println(cheque);
	    }
	}
	
	public void processedCheques() {
		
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
	

}
