package singleDimmensional_array;

import java.util.Arrays;

public class Second_Approach {

	public static void main(String[] args) 
	{
		int a []= {100,200,300,400,500};
        
		System.out.println(a[3]);
		System.out.println(a.length);// this will use for get a size of an array.
		System.out.println(Arrays.toString(a));
		//Achieve individual value
		for (int i =0; i<=4;i++)
		{
			System.out.println(a[i]);
		}
	}

}
