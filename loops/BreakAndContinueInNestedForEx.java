public class BreakAndContinueInNestedForEx {
	
	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		
		for(int i=1; i<=5; i++)
		{
			System.out.println("i = "+i);
			
			for(int j=1; j<=3; j++)
			{
				System.out.println("j = "+j);
				break;
			}
			break;
		}
		
		System.out.println("main method ended!!");
	}

}