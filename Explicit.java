public class Explicit
{
	public static void main(String[] arg)
	{
		byte x = 127; //implicit promotion
		int y = x;
		System.out.println("Value of x:" + x);
		System.out.println("Value of y:" + y);
		System.out.println("====================================");
		
		long z = 1234567890987l; //Explicit promotion
		int a = (int)z;
		System.out.println("Value of z:" + z);
		System.out.println("Value of a:" + a);
		System.out.println("====================================");
		
		int s = 20; //Autoboxing
		Integer b = s;
		System.out.println("Value of s:" + s);
		System.out.println("Value of b:" + b);
		
		int d = b; //Autounboxing
		System.out.println("Value of d:" + d);
		
	}
}