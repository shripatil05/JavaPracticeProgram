public class MethodDemo5{
	
	public static void main(String[] args){
		System.out.println("Main method started!!");
		m1();
		System.out.println("Main method ended!!");
	}
	
	public static void m1(){
		System.out.println("m1 method started");
		m1();
		System.out.println("m1 method ended");
	}
}