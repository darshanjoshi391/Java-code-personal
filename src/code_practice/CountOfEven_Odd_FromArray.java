package code_practice;

public class CountOfEven_Odd_FromArray {

	public static void main(String[] args) 
	{
		int a []= {2,5,6,10,11,15,18,20,22,25};

		int even = 0;
		int odd  = 0;
		
		for (int value:a)
		{
			if(value%2 == 0)
			{
				even++;
			}
			else 
			{
				odd++;
			}
		}
		
		System.out.println("Number of even is :" + even);
		System.out.println("Number of odd is :" + odd);
	}

}
