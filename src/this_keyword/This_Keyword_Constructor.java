package this_keyword;

public class This_Keyword_Constructor {

	int x, y ;
	
	This_Keyword_Constructor (int x , int y) //Constructor using this keyword.
	{
		this.x=x;
		this.y=y;
	}
	
	void Display ()
	{
		System.out.println(x+ "   "+y);
	}
	
	public static void main(String[] args) 
	{
		This_Keyword_Constructor th = new This_Keyword_Constructor(100,200);
		th.Display();

	}

}
