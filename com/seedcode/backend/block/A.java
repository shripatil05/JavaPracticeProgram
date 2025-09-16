public class A{
	static {
		System.out.println("inside A's static block");
	}
	
	public A()
	{
		System.out.println("inside A's no-arg constructor!!");
	}
	{
		System.out.println("inside A's instance block");
	}
	
}