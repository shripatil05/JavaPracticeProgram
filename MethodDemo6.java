public class MethodDemo6{
	
	public static void main(String[] args){
		
		System.out.println("Main method started!!");
        isEven(10);
		System.out.println("Main method ended!!");
	}
	
	public static boolean isEven(int number){
		if(number % 2 == 0){
			System.out.println("Given number is even");
			return true;
		}
		else{
			System.out.println("Given number is not even");
			return false;
		}
	}
}