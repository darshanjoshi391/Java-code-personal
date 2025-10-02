package oops1;

public class Class_Methods_Variable {

	int eId;
	String eName;
	String eJob;
	int eSal;
	
	void display ()
	{
		System.out.println(eId);
		System.out.println(eName);
		System.out.println(eJob);
		System.out.println(eSal);
	}
	public static void main(String[] args) 
	{
		Class_Methods_Variable cls= new Class_Methods_Variable ();
		System.out.println("First Employee Details");
		cls.eId = 101;
		cls.eName ="Darshan";
		cls.eJob = "QA";
		cls.eSal = 50000;
		cls.display();
		
		
		Class_Methods_Variable cls2= new Class_Methods_Variable ();
		System.out.println("Second Employee Details");
		cls2.eId=102;
		cls2.eName="Shubham";
		cls2.eJob="Developer";
		cls2.eSal=60000;
		cls2.display();

	}

}
