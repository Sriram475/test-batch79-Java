package com.exceptions;

import java.util.Scanner;

class InvalidPatientException extends Exception {

	public InvalidPatientException(String message) {
		super(message);
	}
}

class InvalidReasonException extends Exception {

	public InvalidReasonException(String message) {
		super(message);
	}
}

class InvalidAmountException extends Exception {

	public InvalidAmountException(String message) {
		super(message);
	}
}

public class HospitalDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		try {
		System.out.println("Please enter your patient id:");
		String patientid = sc.nextLine();
        if(patientid.isEmpty()) {
        	throw new InvalidPatientException("Patient id cannot be empty");
        }
        
		System.out.println("Please enter your reason for sickness:");
		String reason = sc.nextLine();
		
		if(reason.isEmpty()) {
			throw new InvalidReasonException("Reason cannot be empty");
		}
		
		System.out.println("Please enter amount to pay:");
		double amountToPay = sc.nextDouble();
		if(amountToPay <= 0) {
			throw new InvalidAmountException("Amount cannot be negative");
		}
		

        System.out.println("Patient ID: " + patientid);
        System.out.println("Reason: " + reason);
        System.out.println("Amount: " + amountToPay);

        System.out.println("Hospital registration successful!");
        
		}catch(InvalidPatientException e) {
			e.printStackTrace();
		}catch(InvalidReasonException e) {
			e.printStackTrace();
		}catch(InvalidAmountException e) {
			e.printStackTrace();
		}finally {
			sc.close();
		}
	}

}
