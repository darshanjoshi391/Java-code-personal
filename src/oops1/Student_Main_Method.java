package oops1;

public class Student_Main_Method {

	public static void main(String[] args) 
	{
		Student_Details_withoutMain_Method stud = new Student_Details_withoutMain_Method ();
		stud.ID = 1020;
		stud.Rollno = 10;
		stud.Name = "Mark";
		stud.Grade= 'A';
		stud.display();
		
		//we are able to access another class method because both classes at same package.
	}

}
