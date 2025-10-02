package code_practice;

import java.util.Arrays;

public class Sorting_Array {

	public static void main(String[] args) 
	{
		int a []= {600,100,300,200,700,500,};
		
		System.out.println("Before Sorting: " + Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After Sorting: " + Arrays.toString(a));

	}

}
