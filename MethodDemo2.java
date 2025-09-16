public class MethodDemo2{
	
	public static void main(String[] args){
		System.out.println("Main method started");
		int result = addition(10,20);
		System.out.println("Result is" +result);
		int square = result * result;
		System.out.println("Square is:" +square);
		subtraction(30,20);
		System.out.println("Main method ended");
	}
	
	public static int addition(int number1, int number2){
		int sum = number1 + number2;
		System.out.println("Addition is "+sum);
		return sum;
	}
	
	public static void subtraction(int num1, int num2){
		int subtraction = num1 - num2;
		System.out.println("Subtraction is:"+subtraction);
		
	}
	
}