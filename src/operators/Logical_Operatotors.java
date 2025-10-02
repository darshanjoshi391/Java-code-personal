package operators;

public class Logical_Operatotors {

	public static void main(String[] args) 
	{
          //Logical operators && = and , || = or,  !=not 
		// We can compare multiple values 
		
		boolean x=true;
		boolean y=false; 
		
		System.out.println(x && y);
		System.out.println(x || y);
		System.out.println(!x); 
		System.out.println(!y);
		
		boolean b1=10>20;
		System.out.println(b1);
		
		boolean b2=20>10;
		System.out.println(b2);
		
		System.out.println(b1 && b2);
		System.out.println(b1 || b2);
		
		System.out.println((10<20) && (20>10));
		System.out.println((10<20) || (20>10));
	}

}
