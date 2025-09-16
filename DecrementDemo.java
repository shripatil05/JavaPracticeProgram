public class DecrementDemo{
	public static void main(String[] args){
		int a1 = 10;
		int result1 = --a1;
		
		System.out.println("pre decrement:"+result1);
		System.out.println("a1 = "+a1);
		
		int a2 = 20;
		int result2 = a2--;
		
		System.out.println("post decrement:"+result2);
		System.out.println("a2 ="+a2);
	}
}