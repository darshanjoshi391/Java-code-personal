package this_keyword;

public class This_Keyword {

	int x , y ; //class variable or instance variable 
	
	void SetData ( int x, int y)
	{
		this.x = x; //with the help of this keyword we are pointing to the variable if we have same variable name.(Differentiation)
		this.y = y;
	}
	void display ()
	{
		System.out.println(x+ "   "+y);
	}
	

	public static void main(String[] args) 
	{
      This_Keyword th = new This_Keyword ();
      th.SetData(10, 20);
      th.display();

	}

}
