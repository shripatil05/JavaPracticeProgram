
import java.util.Scanner;

public class SwitchCaseDemo2 {
	
	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number1 : ");
		
		int inputNum1 = sc.nextInt();

		System.out.println("Enter Number2 : ");
		
		int inputNum2 = sc.nextInt();
		
		System.out.println("You have entered : "+inputNum1 + " and "+ inputNum2);
		
		System.out.println("Choose mathematical operation : (+,-,*,/,%) " );
		
		char operation = sc.next().charAt(0);
		
		int result = mathOpration(inputNum1, inputNum2, operation);
		
		System.out.println("Result of chosen operation is : "+result);
		
		System.out.println("main method ended!!");
		
	}

	private static int mathOpration(int inputNum1, int inputNum2, char operation) {
	
		int result = 0;
		
		switch(operation)
		{
		case '+':
			System.out.println("You have chose addition operation !!");
			result = inputNum1 + inputNum2;
			break;
			
		case '-':
			System.out.println("You have chose substraction operation !!");
			result = inputNum1 - inputNum2;
			break;
			
		case '*':
			System.out.println("You have chose multiplication operation !!");
			result = inputNum1 * inputNum2;
			break;
			
		case '/':
			System.out.println("You have chose division operation !!");
			result = inputNum1 / inputNum2;
			break;
			
		case '%':
			System.out.println("You have chose modulo operation !!");
			result = inputNum1 % inputNum2;
			break;
			
			default:
				System.out.println("Invalid operator!!!");
		}
		
		return result;
	}


}
