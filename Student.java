public class Student{
	
	int rollNumber;
	String name;
	int marks;
	static String schoolName = "ABC school";
	
	public static void main(String[] args){
	Student s1 = new Student();
	
	s1.rollNumber = 10;
	s1.name = "Ram";
	s1.marks = 90;
	
	System.out.println("RollNumber is:"+s1.rollNumber);
	System.out.println("Name of Student is:"+s1.name);
	System.out.println("Marks of Student is:"+s1.marks);
	System.out.println("School name  is:"+s1.schoolName);
	
	System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	
	Student s2 = new Student();
	s2.rollNumber = 20;
	s2.name = "Shyam";
	s2.marks = 80;
	
	System.out.println("RollNumber is:"+s2.rollNumber);
	System.out.println("Name of Student is:"+s2.name);
	System.out.println("Marks of Student is:"+s2.marks);
	System.out.println("School name is:"+s2.schoolName);
	
	System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	
	Student s3 = new Student(); 
	s3.rollNumber = 30;
	s3.name = "Sita";
	s3.marks = 85;
	
	System.out.println("RollNumber is:"+s3.rollNumber);
	System.out.println("Name of Student is:"+s3.name);
	System.out.println("Marks of Student is:"+s3.marks);
	System.out.println("School name  is:"+s3.schoolName);
	}
}