package code_practice;

import java.util.Arrays;

public class Sorting_String_Array {

	public static void main(String[] args) 
	{
		String a [] = {"D","B","E","A","C"};
		System.out.println("Before sorting: " +Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After sorting: " +Arrays.toString(a));
	}

}
