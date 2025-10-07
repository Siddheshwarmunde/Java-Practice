package number_questions;

public class C17_Factorial_Iterative {

	public static int factorialIter (int n) {
		int fact = 1;
		for(int i = 1; i<= n; i++) {
			fact *= i;
		}
		return fact;
	}
	
	public static void main(String[] args) {
		int num = 5;
		System.out.println("Iterative : " + factorialIter(num));
	}
}
