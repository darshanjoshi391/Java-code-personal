package code_practice;

import java.util.Scanner;

public class Searching_Array_Element {

	public static void main(String[] args) {
		// searching an element 7
		int a[] = { 5, 7, 3, 4, 9 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int search_num = sc.nextInt();

		boolean status = false;

		for (int i = 0; i <= 4; i++) 
		{
			if (search_num == a[i]) 
			{
				System.out.println("Element found");
				status = true;
				break;
			}

			/*
			 * if(search_num!=a[i]) { System.out.println("Element not found"); }
			 */
		}
		if (status == false) 
		{
			System.out.println("Element not found");
		}
	}

}
