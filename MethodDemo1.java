public class MethodDemo1{
	
	public static void main(String[] args){
		System.out.println("Main method started");
		MethodDemo1 obj = new MethodDemo1();
		obj.m1();
		m2(10,20);
		System.out.println("Main method ended");
	}
	public void m1(){
		int a = 10;
		int square = a * a;
		System.out.println("Square of " +a+ " is " +square);
	}
	public static void m2(int a, int b){
		int c = a + b;
		System.out.println("addition of "+ a + " and " + b +" is: "+c);
	}
}