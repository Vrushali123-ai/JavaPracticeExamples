package com.example.variables;

public class FinalVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//A final variable is used to make a value unchangeable, which helps keep the program secure, reliable, and prevents accidental changes.
	
		final int Employee_Id=315;
		
		//Employee_Id=316; if i going to value change here it will give me compile-time error that final variable cannot change.
		
		System.out.println(Employee_Id);
	}

}
