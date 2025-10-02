package code_practice;

public class Array_Even_Odd_EnhanceLoop {

	public static void main(String[] args) 
	{
		int a []= {1,2,3,4,5,6};
	
	    System.out.println("Even Number.....");
	    for (int value:a)
	    {
	    	if (value%2==0)
	    	{
	    		System.out.println(value);
	    	}
	    }
	    
	    System.out.println("Odd Number.....");
	    for (int value:a)
	    {
	    	if (value%2!=0)
	    	{
	    		System.out.println(value);
	    	}
	    }
	}

}
