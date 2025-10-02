package two_dimmensional_array;

public class Enhance_loop {

	public static void main(String[] args)
	{
		int a [][]=  {{100,200},{300,400},{500,600}};

		for (int array[]:a)
		{
			for (int x:array)
			{
				System.out.println(x + " ");
			}
		}
	}

}
