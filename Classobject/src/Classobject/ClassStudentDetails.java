package Classobject;
// Create a class Student with attributes rollNo, name, and marks.Aaccept details from the user. Create multiple student objects and print their details.
class Student{
	String name;
	int rollno;
	double marks;
	Student (){
		name = "James";
		rollno = 1;
		marks = 75;
	}
	Student(String n, int r, double m){
		name = n;
		rollno = r;
		marks = m;
	}
	void display() {
		System.out.println("Name of the student is: " + name);
		System.out.println("Rollno of Student is: "+ rollno );
		System.out.println("Marks of the Student is: "+ marks );
	}
}

public class ClassStudentDetails {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student ();
		s1.display();
		Student s2 = new Student("Bob", 2, 35);
		s2.display();
		
	}
}
