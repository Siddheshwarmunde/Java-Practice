package number_questions;

public class C21_SumOfDigits {
	public static void main(String[] args) {
		int num = 12345;
		int sum = 0;

		while (num > 0) {
			sum += num % 10; // add last digit
			num /= 10; // remove last digit
		}
		System.out.println("sum of digits : " + sum);
	}
}
