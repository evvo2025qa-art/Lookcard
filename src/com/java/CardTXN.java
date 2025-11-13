package com.java;

import java.util.Scanner;

public class CardTXN {
	// To check the Card Transaction Amount Calculation

	public static void main(String[]args) {
		Scanner s= new Scanner(System.in);
		
		System.out.println("Enter total outstanding balannce");
		double totalOutstandingBal = s.nextDouble();
		
		System.out.println("Enter Total statement Balance ");
		double statementBalance = s.nextDouble();
		
		System.out.println("Enter Available Credit limit");
		double availableCredLtd = s.nextDouble();
		
		System.out.println("Enter Total Credit limit");
		double totalCredLtd = s.nextDouble();
		
		System.out.println("Enter available Collateral");
		double availableColl = s.nextDouble();
		
		System.out.println("Enter Total Deposit wallet balance");
		double totalDepoLtd = s.nextDouble();
		
		System.out.println("Enter Total repayment wallet Balance");
		double totalRepay=s.nextDouble();
		
		
		System.out.println("Enter card Txansaction Amount in USD only");
		double cardTxn = s.nextDouble();
		
		double AdminCardTxnFee =2.5;
		double percent1;
		percent1 = (float)((cardTxn/100)*AdminCardTxnFee);
		System.out.println("Admin Transaction Fee(2.5%) is = "+percent1);
		
		//If Card txn Amount is in Pending state
		
		double balAvailCredLtd;
		balAvailCredLtd =(cardTxn+percent1);
		System.out.println("Total card Transaction Amount with Transaction Fee " + balAvailCredLtd);
		
		double remainAvailCredLtd;
		remainAvailCredLtd = totalCredLtd-(percent1+cardTxn);
		
		// If the card txn Amount is cleared [Collateral]
		
		double remainOutStanding;
		remainOutStanding=totalOutstandingBal+(percent1+cardTxn);
		System.out.println("Current Outstanding Balance is = "+remainOutStanding);
		
		System.out.println("Statement Balance is "+statementBalance);
		System.out.println("Available credit limit is "+remainAvailCredLtd);
		System.out.println("Available collateral is "+availableColl);
		System.out.println("Total Deposit wallet Amount  is "+totalDepoLtd);
		System.out.println("Total Repayment wallet balance is "+totalRepay);
		
		//Remain Availble cred Ltd
		
		
		//remain Collateral
		//System.out.println();
		
		
		
				
				
		
	}
}
