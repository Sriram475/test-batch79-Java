package com.exceptions;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception{
	
	InvalidLicenseNumberException(String message){
		super(message);	
	}
}
class InvalidAgeForRegistrationException extends Exception{
	
	InvalidAgeForRegistrationException(String message){
		super(message);
	}
}
class DrivingTestNotQualifiedException extends Exception{
	
	DrivingTestNotQualifiedException(String message){
		super(message);
	}
}
class InsufficientAmountException extends Exception{
	
	InsufficientAmountException(String message){
		super(message);	
	}
	
}
public class vehicleRegistration {

	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 
	 try {
	 System.out.println("please enter your age");
	 int customerAge =sc.nextInt();
	 if(customerAge < 18) {
		 throw new InvalidAgeForRegistrationException("Invalid age for Registration");
	 }
	 sc.nextLine();
	 System.out.println("please enter your license number");
	 String licenseNumber = sc.nextLine();
	 if(licenseNumber.length()<8) {
		 throw new InvalidLicenseNumberException("Invalid License number");
	 }
	 System.out.println("please enter the result of your test (Yes | No)");
	 String result = sc.nextLine();
	 if(result.equalsIgnoreCase("no")) {
		 //throw new DrivingTestNotQualifiedException("Customer is not qualified for the driving test");
	 }
	 System.out.println("please enter the amount");
	 int amount = sc.nextInt();
     if(amount < 1500) {
    	 throw new InsufficientAmountException("Invalid amount entered");
     }
     

     System.out.println("Age is: " + customerAge);
     System.out.println("License Number is: " + licenseNumber);
     System.out.println("Result is: " + result);
     System.out.println("Amount is: " + amount);

     System.out.println("Vehicle registration successful!");
	 }catch(InvalidAgeForRegistrationException e) {
		 e.printStackTrace();
	 }catch(InvalidLicenseNumberException e) {
		 e.printStackTrace();
	 }catch(InsufficientAmountException e) {
		 e.printStackTrace();
	 }finally {
		 sc.close();
	 }
	}

}
