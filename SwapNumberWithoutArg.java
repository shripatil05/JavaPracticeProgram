public class SwapNumberWithoutArg{
	public static void main(String[] args){
		int a = 78;
		int b = 98;
		
		System.out.println("a ="+a);
		System.out.println("b ="+b);
		
		System.out.println("------------------------------------");
		
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("a ="+a);
		System.out.println("b ="+b);
	}
}