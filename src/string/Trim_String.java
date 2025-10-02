package string;

public class Trim_String {

	public static void main(String[] args) 
	{
		String s = "Welcome  ";
		System.out.println("Before trimming :" + s.length());
		//trim method is use for trim the blank spaces from right and left  and it will not trim between space.
		String a= s.trim();
		System.out.println("After trimming :" + a.length());
	}

}
