package two_dimmensional_array;

public class Third_Approach {

	public static void main(String[] args) 
	{
		int a [][]= { {100,200},{300,400},{500,600}};
		
		//now reading the array value using for loop 
		
		for (int i=0;i<=2;i++) //this loop for row
		{
			for (int j=0;j<=1;j++)
			{
				System.out.println(a[i][j]);
			}
		}
	
	}

}
