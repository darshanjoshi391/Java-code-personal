package scanner_class;

import java.util.Scanner;

public class TakingMultipleInput {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
				
				//Taking multiple inputs
		        System.out.println("Enter a number");
		        int num1=sc.nextInt();
			    
		        System.out.println("Enter a number");
		        int num2 = sc.nextInt();
		        
		        
		        System.out.println("Sum of two numbers: " +(num1+ num2)); //if we are adding two values then keep it in bracket. 
	}

}
