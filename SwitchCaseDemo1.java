
import java.util.Scanner;

public class SwitchCaseDemo1 {
	
	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter T-shirt size :");
		
		String inputSize = sc.next();
		
		System.out.println("You have entered : "+inputSize);
		
		inputSize = inputSize.toUpperCase();
		
		System.out.println("after converting to upeercase : "+inputSize);
		
		int tshirtSizeInNumber = calculateSizeInNumber(inputSize);
		
		System.out.println("T-shirt size in number is : "+tshirtSizeInNumber);
		
		System.out.println("main method ended!!");
		
	}

	private static int calculateSizeInNumber(String inputSize) {
		
		int result = 0;
		
		switch(inputSize)
		{
		case "SMALL":
			result = 28;
			System.out.println("assining 28 as size");
			break;
			
		case "MEDIUM":
			result = 32;
			break;

		case "LARGE":
			result = 40;
			break;

		case "EXTRA_LARGE":
			result = 42;
			break;
			
			default:
				System.out.println("Invalid Size!!!");
		}
		
		return result;
		
	}

}
