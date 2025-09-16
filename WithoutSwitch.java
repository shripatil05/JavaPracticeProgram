
import java.util.Scanner;

public class WithoutSwitch {
	
	public static void main(String[] args) {
		
			System.out.println("main method started!!");
			
			int enteredNumber;
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Day in Number :");
			enteredNumber = sc.nextInt();
			
			String res = numberToDay(enteredNumber);
			
			System.out.println("Equivalent day of number is :"+res);
			
			System.out.println("main method ended!!");
		
	}

	
	public static String numberToDay(int inputNumber)
	{
		// 1 == Sunday, 2 == Monday, 3 == Tuesday... etc, 8 == invalid day
		
		System.out.println("INput number is: "+inputNumber);
		
		if(inputNumber == 1)
		{
			return "SUNDAY";
		}
		else if(inputNumber == 2)
		{
			return "MONDAY";
		}
		else if(inputNumber == 3)
		{
			return "TUESDAY";
		}
		else if(inputNumber == 4)
		{
			return "WEDNESDAY";
		}
		else if(inputNumber == 5)
		{
			return "THURSDAY";
		}
		else if(inputNumber == 6)
		{
			return "FRIDAY";
		}
		else if(inputNumber == 7)
		{
			return "SATURDAY";
		}
		else 
		{
			return "INVALID DAY!!!";
		}
			
	}
}
