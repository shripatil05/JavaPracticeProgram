public class MethodDemo4{
	
	public static void main(String[]args){
		System.out.println("Main method started!!");
		int result = addition(10,30);
		System.out.println("Result of addition is:"+result);
		int result2 = square(result);
		System.out.println("Square of "+result+ " is: "+result2);
		System.out.println("Main method ended!!");
	}
	
	public static int addition(int number1, int number2){
		int sum = number1 + number2;
		//System.out.println("Addition of "+number1+ " and "+number2+ " is "+sum);
		return sum;
	}
	
	public static int square(int num){
		int square = num * num;
		//System.out.println("Square of "+num+ "is "+square);
		return square;
	}
	
}