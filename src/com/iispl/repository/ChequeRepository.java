package com.iispl.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import com.iispl.enums.ChequeStatus;
import com.iispl.model.Cheque;

public class ChequeRepository {

	private static final Map<String, Cheque> chequeMap = new HashMap<>();

	static {

	    chequeMap.put("CH1001",
	        new Cheque(
	            "CH1001",
	            new BigDecimal("10000.00"),
	            LocalDate.of(2026, 1, 10),
	            "1001001001",
	            "HDFC Bank",
	            LocalDate.of(2026, 1, 11),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1002",
	        new Cheque(
	            "CH1002",
	            new BigDecimal("25000.50"),
	            LocalDate.of(2026, 1, 12),
	            "1001001002",
	            "ICICI Bank",
	            LocalDate.of(2026, 1, 13),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1003",
	        new Cheque(
	            "CH1003",
	            new BigDecimal("5000.75"),
	            LocalDate.of(2026, 1, 15),
	            "1001001003",
	            "State Bank of India",
	            LocalDate.of(2026, 1, 16),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1004",
	        new Cheque(
	            "CH1004",
	            new BigDecimal("18000.00"),
	            LocalDate.of(2026, 1, 18),
	            "1001001004",
	            "Axis Bank",
	            LocalDate.of(2026, 1, 19),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1005",
	        new Cheque(
	            "CH1005",
	            new BigDecimal("7500.25"),
	            LocalDate.of(2026, 1, 20),
	            "1001001005",
	            "Punjab National Bank",
	            LocalDate.of(2026, 1, 21),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1006",
	        new Cheque(
	            "CH1006",
	            new BigDecimal("32000.00"),
	            LocalDate.of(2026, 1, 22),
	            "1001001006",
	            "Canara Bank",
	            LocalDate.of(2026, 1, 23),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1007",
	        new Cheque(
	            "CH1007",
	            new BigDecimal("14500.80"),
	            LocalDate.of(2026, 1, 25),
	            "1001001007",
	            "Bank of Baroda",
	            LocalDate.of(2026, 1, 26),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1008",
	        new Cheque(
	            "CH1008",
	            new BigDecimal("9800.40"),
	            LocalDate.of(2026, 1, 28),
	            "1001001008",
	            "Union Bank of India",
	            LocalDate.of(2026, 1, 29),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1009",
	        new Cheque(
	            "CH1009",
	            new BigDecimal("41000.90"),
	            LocalDate.of(2026, 2, 2),
	            "1001001009",
	            "Kotak Mahindra Bank",
	            LocalDate.of(2026, 2, 3),
	            ChequeStatus.PROCESSDED
	        )
	    );

	    chequeMap.put("CH1010",
	        new Cheque(
	            "CH1010",
	            new BigDecimal("22000.00"),
	            LocalDate.of(2026, 2, 5),
	           "",
	            "Indian Bank",
	            LocalDate.of(2026, 2, 6),
	            ChequeStatus.PROCESSDED
	        )
	    );
	}

	public static Map<String, Cheque> getChequemap() {
		return chequeMap;
	}
	
	
	
}
