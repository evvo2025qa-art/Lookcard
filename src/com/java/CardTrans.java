package com.java;

import java.util.Scanner;

public class CardTrans {

	public static void main(String[]args) {
		Scanner s= new Scanner(System.in);
		System.out.println("Total Outstanding");
		double outstanding = s.nextDouble();
		System.out.println("Total Statement Balance");
		double statement = s.nextDouble();
		System.out.println("Available credit limit");
		double AvailableCredLtd = s.nextDouble();
		System.out.println("Total credit limit");
		double TotalCredLtd = s.nextDouble();
		System.out.println("Total Available collateral");
		double AvailableCollateral = s.nextDouble();
		System.out.println("Total repayment wallet");
		double RepaymentWallet = s.nextDouble();
		
		System.out.println("Deposit wallet Balance ");
		
		double Depositwal =s.nextDouble();
		System.out.println("Transaction amount");
		double txnamt = s.nextDouble();
		double avacred;
		avacred=s.nextDouble();
		double remainOut;
		
		
//Card Transactions percentage [FX fee and Transaction fee calculator
		
		double txn = 2.5 ;
		double txn1 =2;
	double percent1;
	double percent2;
	double percent3;
	percent1 = (double)((txnamt/100)*2.5);
	System.out.println("Transaction fee 2.5% is " + percent1);
	percent2 =(double)((txnamt/100)*2);
	System.out.println("FX fee 2% is = " + percent2);
	
	double totalpercent;
	totalpercent=percent1+percent2;
	double deductamt =totalpercent+txnamt;
	System.out.println("Deducted amt from avalable cred ltd is "+deductamt);
	
	// Amount deduction [Pending]
	
	avacred =AvailableCredLtd-deductamt;
	System.out.println("Note if amount is in pending state = " + avacred);
	
	
	//Amount is cleared [outstanding bal]
	
	
	remainOut = avacred+outstanding;
	System.out.println("Total outstanding balance is " + remainOut);
	
	//available cred ltd
	
	System.out.println("Available credit limit is =" +avacred);
	
	//
	
	
	System.out.println("Total repayment wallet is" +RepaymentWallet);
	System.out.println("Deposit wallet Balance "+Depositwal);
	
	
	
	
		
		
		
	}
}
