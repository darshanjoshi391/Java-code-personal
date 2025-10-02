package operators;

public class Increment_Opeartors {

	public static void main(String[] args) 
	{
		int a =10;
		a++;
		System.out.println(a);
        
		
		//post increment 
		int a1 = 10;
		int res = a1++;
		System.out.println(res);
		
		//pre increment
		int b1 = 10;
		int res1 = ++b1;
		System.out.println(b1);
		
		//post decrement 
		int a2=100;
		int res2=a2--;
		System.out.println(res2);
		
		//pre decrement 
		int b2 = 100;
		int res3 = --b2;
		System.out.println(res3);
	}

}
