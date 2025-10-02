package code_practice;

public class Palindrom_number {

	public static void main(String[] args) 
	{
          int i =121;
          int temp=i;
          int rev = 0, rem;
          
          while (temp!=0)
          {
        	  rem  = temp%10;
        	  rev  = rev*10 + rem;
        	  temp = temp/10;
        	  
          }
          if (i == rev)
          {
        	  System.out.println(i + " This number is palindrome");
          }
          else
          {
        	  System.out.println(i + " This is not a palindrome number ");
          }
	}

}
