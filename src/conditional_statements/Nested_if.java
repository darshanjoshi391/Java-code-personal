package conditional_statements;

public class Nested_if 
{

	public static void main(String[] args) 
	{
		int age = 25;

        if (age > 18) 
		{
            System.out.println("You are an adult");

            if (age > 60) 
			{
                System.out.println("You are a senior citizen");
            } else 
			{
                System.out.println("You are not a senior citizen");
            }
        } else 
		{
            System.out.println("You are not an adult");
        }
	}
}      
