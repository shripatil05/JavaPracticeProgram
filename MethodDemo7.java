public class MethodDemo7{
	
	public static void main(String[] args){
		char result = grade(34);
		System.out.println("calculated grade is:"+result);
	}
	
	public static char grade(int marks){
		if(marks >= 90 && marks <= 100){
			return 'A';
		}
		else if(marks >= 80 && marks < 90){
			return 'B';
		}
		else if(marks >= 70 && marks < 80){
			return 'C';
		}
		else if(marks >= 50 && marks < 70){
			return 'D';
		}
		else if(marks >= 35 && marks < 50){
			return 'E';
		}
		else{
			return 'F';
		}
	}
}