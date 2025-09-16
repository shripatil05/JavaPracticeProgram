public class Person{
	int rollNumber;
	String name;
	int marks;
	
	private Person(String name, int marks){
		this.name = name;
		this.marks = marks;
	}
	
	public Person(){
		
	}
	
	public Person( String name, int rollNumber,int marks){
		this.name = name;
		this.rollNumber = rollNumber;
		this.marks = marks;
	}
}