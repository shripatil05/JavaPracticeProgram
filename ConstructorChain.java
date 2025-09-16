public class ConstructorChain{
	
	public static void main(String[] args){
		
		Person p1 = new Person("Shri",10,90);
		
		System.out.println("Person name is:"+p1.name);
		System.out.println("Person rollnumber is:"+p1.rollNumber);
		System.out.println("Person Marks are:"+p1.marks);
		
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		
		Person p2 = new Person();
		System.out.println("Person name is:"+p2.name);
		System.out.println("Person Marks are:"+p2.marks);
		
	}
}