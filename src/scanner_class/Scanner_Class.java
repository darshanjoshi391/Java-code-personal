package scanner_class;

import java.util.Scanner;

public class Scanner_Class {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
        //Scanner is predefine class i java which is used to take an input from class
		
		// Integer 
		System.out.println("Please enter a number");
		int number = sc.nextInt(); //next is used to take a data from console and it is storing inside the variable.
	    System.out.println("Entered number is:" + number);
	    
	    //Decimal Number 
	    System.out.println("Please enter decimal number");
	    double decimal = sc.nextDouble();
	    System.out.println("Add Decimal number here:" + decimal);
	    
	    
	    //Provide string
	    System.out.println("Please add your namme");
	    String name = sc.next();
	    System.out.println("Your name is:" + name);
	}

}
