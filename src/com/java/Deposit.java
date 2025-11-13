package com.java;

import java.util.Scanner;

public class Deposit {
	public static void main(String[]agrs) {
		Scanner s= new Scanner(System.in);
		System.out.println("Outstanding balance");
		double Out=s.nextDouble();
		System.out.println("Avalable credit limit");
		double Ava=s.nextDouble();
//		System.out.println(Ava);
		System.out.println("Tot credit limit");
		double Totcred = s.nextDouble();
//		System.out.println(Totcred);
		System.out.println("available collateral");
		double Col =s.nextDouble();
//		System.out.println(Col);
		System.out.println("Deposited amount");
		System.out.println("Deposit wallet balance");
		double DepositWallet = s.nextDouble();
		
		

		double Dep =s.nextDouble();
		
		double percent1;
		double percent2;
		double AdFee;
		
		
		double per1=80;
		double per2=20;
		
		percent1 = (float)((Dep/100)*per1);
		System.out.println("80% of " + Dep +"is = " +percent1);
		percent2 = (float)((Dep/100)*per2) ;
		System.out.println("20% of" + Dep + "is = " + percent2);
		
		AdFee = (float)(((percent1+percent2)/100)*2.5);
		System.out.println("2.5% of deposit amount" +(percent1+percent2)+"is = "+ AdFee);
		
		
		//float 
		double avacred;
		avacred = Ava+percent1;
		System.out.println("Total available credit limit is" + avacred);
		
		double totcol;
		totcol = percent2+Col;
		System.out.println("Total collateral is " + totcol);
		
		double totout;
		totout =Out+AdFee;
		System.out.println("Total outstanding balance is " + totout);
		
		DepositWallet=(percent1+percent2)+DepositWallet;
		System.out.println("Deposit wallet balance is "+ DepositWallet);
		
		
		double perage;
		perage = (avacred/Totcred)*100;
		
		
		
		double pe;
		pe=100-perage;
		System.out.println("Credit limit used percentage is = " + pe);
		
		
		
		
		
	}
	
}
