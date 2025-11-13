package com.java;

import java.util.Scanner;

public class DepositWallet {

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
		
		
		System.out.println("Enter Deposit Amount ");
		double depoAmt = s.nextDouble();
		
		// Amount Deposited
		
		double depositAdminFee = 2.5;
		double collateralFee = 20;
		
		double adminFeeValue;
		adminFeeValue= (float)((depoAmt/100)*depositAdminFee);
		System.out.println("Deposit Admin Fee 2.5% of  "+depoAmt+"is "+adminFeeValue);
		
		double collateralVal;
		collateralVal=(float)((depoAmt/100)*collateralFee);
		System.out.println("Collateral Fee 20% of "+depoAmt+"is "+collateralVal);
		
		
//		double totalFeeDeducted;
//		totalFeeDeducted=depoAmt+(adminFeeValue+collateralVal);
//		System.out.println("Total deposited value with Admin and Collateral Fee "+totalFeeDeducted );
		
//		// total collateral value
//		double colVal;
//		colVal = collateralVal+availableColl;
//		System.out.println("\n"+"Total Collateral Value is " + colVal);
		
		// Available Outstanding 
		
		double outVal;
		outVal= adminFeeValue+totalOutstandingBal;
		System.out.println("\n"+"Total Outstanding Balance is "+ outVal);
		
		//Total Deposit credit limit
		
		
		double totCredLtd;
		totCredLtd = (availableCredLtd-adminFeeValue)+(depoAmt-collateralVal);
		System.out.println("\n"+"Total Available credit limit is = " + totCredLtd);
		
		//double collateral
		double collBal;
		collBal = availableColl+collateralVal;
		System.out.println("\n"+"Total Collateral Balance is = " + collBal);
		
		//Deposit wallet bal
		
		double depWalBal;
		depWalBal = totalDepoLtd+depoAmt;
		System.out.println("\n"+"Total Deposit wallet Balance is = " + depWalBal);
		
		
		
		
	}
}
