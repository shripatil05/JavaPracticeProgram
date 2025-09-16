
public class B extends A{
	static {
		System.out.println("inside B's static block");
	}
	
	public B()
	{
		System.out.println("inside B's no-arg constructor!!");
	}
	{
		System.out.println("inside B's instance block");
	}
	
}