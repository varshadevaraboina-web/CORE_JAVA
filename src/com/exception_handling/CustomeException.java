
package com.exception_handling;

import java.util.Scanner;

public class CustomeException {
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) throws HopitalPortalException {

		System.out.println("Well Come to ViVa Hospital....");
		System.out.println("Enter id number");
		int id=sc.nextInt();
		
		System.out.println("Reason for sickness");
		String sickness=sc.next();
		
		System.out.println("Enter amount");
		int amountToPay=sc.nextInt();
		
		
		if(id>=100) {
			System.out.println("your id is"+" "+id);
			
		}else {
			throw new HopitalPortalException("invalidPatientIdException id number");
		}
		
		if(sickness!=null) {
			System.out.println("Your Mentioned Sickness is:"+" "+sickness);
			
		}else {
			throw new HopitalPortalException("invalidPatientIdException you must give reason");
		}
		
		if(amountToPay>0) {
			System.out.println("Fee Amount is"+" "+amountToPay);
			
		}else {
			throw new HopitalPortalException("invalidAmountException please give correct");
		}
		
	}

}
