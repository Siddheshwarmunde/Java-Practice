package number_questions;

public class C23_Reverse_Number {
	public static void main(String[] args) {
		int num = 12345678;
		int rev = 0;

		while (num > 0) {
			int d = num % 10;
			rev = rev * 10 + d;
			num /= 10;
		}
		System.out.println("Reversed number is :  " + rev);
	}
}
