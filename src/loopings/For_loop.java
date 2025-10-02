package loopings;

public class For_loop {

	public static void main(String[] args) 
	{
        // print 1 to 10
		// print even number 
		// print even number using conditional statements 
		// print 10 to 1 
		// Palindrome number (eg:121 --> 121)
		// count number (1234 --> 4)
		// count even and odd number in give number (1234 --> how many even and odd )
		// find sum of digits (1234 --> total of this digit)
		
		
		/*for (int a=1; a<=10; a++)
		{
			System.out.println(a);
		}*/
		
		/*for (int i=2; i<=10; i+=2)
		{
			System.out.println(i);
		}*/
		
	    /*for (int i=1; i<=10; i++)
		{
			if (i%2==0)
			{
				System.out.println(i);
			}
		}*/
		
		/*for(int i=10; i>=1; i--)
		{
			System.out.println(i);
		}*/
		
		
		int num = 1234;
		int count = 0;
		while (num>0)
		{
			num=num/10;
			count++;
		}
		System.out.println("Digits of number " + count);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
