public class Student2{
	
	int rollNumber;
	String name;
	int marks;
	static String schoolName = "ABC high school";
	
	public Student2(int rn, String nm, int mks){
		this.rollNumber = rn;
		this.name = nm;
		this.marks = mks;
	}
	
	public Student2(String name, int marks){
		this.name = name;
		this.marks = marks;
	}
	
	public Student2(){
		
	}
	
	public static void main(String[] args){
		Student2 s1 = new Student2(10,"ram",80);
		
		System.out.println("Student rollNumber is:"+s1.rollNumber);
		System.out.println("Student Name is:"+s1.name);
		System.out.println("Student marks Are:"+s1.marks);
		System.out.println("School name is:"+s1.schoolName);
		
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		
		Student2 s2 = new Student2("ram",85);
		
		System.out.println("Student rollNumber is:"+s2.rollNumber);
		System.out.println("Student Name is:"+s2.name);
		System.out.println("Student marks Are:"+s2.marks);
		System.out.println("School name is:"+s2.schoolName);
		
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		
		Student2 s3 = new Student2();
		
		System.out.println("Student rollNumber is:"+s3.rollNumber);
		System.out.println("Student Name is:"+s3.name);
		System.out.println("Student marks Are:"+s3.marks);
		System.out.println("School name is:"+s3.schoolName);
	}
	
}