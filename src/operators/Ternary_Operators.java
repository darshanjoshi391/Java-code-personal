package operators;

public class Ternary_Operators {

	public static void main(String[] args) 
	{
		 //Example 1
         int a =200, b=100;
         int res = (a>b)? a:b;
         System.out.println(res);
         
         //Example 2
         int a1 =200, b1=100;
         int res2 =(a<b)? a:b;
         System.out.println(res2);
         
         //Example 3 
         int person_age =10;
         String res3=(person_age>=18)? "Eligle for vote" : "Not eligible for vote";
         System.out.println(res3);
	}

}
