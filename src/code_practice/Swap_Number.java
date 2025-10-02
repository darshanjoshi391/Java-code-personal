package code_practice;

public class Swap_Number {

	public static void main(String[] args) 
	{
		int a = 10, b=20;
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("Value of a :" + a);
		System.out.println("Value of b :" + b);
		
	}

}
