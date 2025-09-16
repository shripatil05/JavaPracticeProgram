public class TernaryDemo{
	public static void main(String[] args){
		int age = 19;
		
		//String result;
		//if(age > 18){
		//	result ="Valid voter"
		//}
		//else{
		//	result ="Invalid voter"
		//}
		
		String result = (age > 18)? "Valid voter!!" : "Invalid voter!!";
		System.out.println(result);
	}
}