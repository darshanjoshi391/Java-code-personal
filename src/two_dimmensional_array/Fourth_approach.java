package two_dimmensional_array;

public class Fourth_approach {

	public static void main(String[] args) 
	{
		int a [][]= {{100,200}, {300,400},{500,600}};

		for (int i=0; i<a.length; i++) //row 
		{
			for (int j=0; j<a[i].length; j++) //why we are adding i here because we need to find the number of rows in i. 
			{
				System.out.println(a[i][j]);
			}
		}
	}

}
