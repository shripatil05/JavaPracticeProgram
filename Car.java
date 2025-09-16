public class Car{
	int makeYear;
	String company;
	int gear;
	
	{
		System.out.println("inside cars instance block-1");
	}
	
	{
		System.out.println("inside cars instance block-2");
	}
	
	static{
		System.out.println("inside cars static block--1");
	}
	static{
		System.out.println("inside cars static block--2");
	}
	
	public Car()
	{
		
	}
	public Car(int makeYear, String company, int gear){
		this.makeYear = makeYear;
		this.company = company;
		this.gear = gear;
	}
	
	public static void main(String[] args){
		System.out.println("Main method started!!");
		Car c1 = new Car();
		m2();
		c1.m1();
		System.out.println(c1.makeYear);
		System.out.println(c1.company);
		System.out.println(c1.gear);
		
		Car c2 = new Car(2025,"BMW", 6);
		
		System.out.println(c2.makeYear);
		System.out.println(c2.company);
		System.out.println(c2.gear);
		
		System.out.println("Main method ended!!");
	} 
	
	public void m1(){
		System.out.println("inside m1 method");
	}
	
	public static void m2(){
		System.out.println("inside m2 method");
	}
}