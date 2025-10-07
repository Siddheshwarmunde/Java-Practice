package number_questions;

public class C16_ArmstrongNumber {
	public static void main(String[] args) {
		int num = 153;
		int temp = num;
		int sum = 0;
		int digits = String.valueOf(num).length();

		while (temp > 0) {
			int d = temp % 10;
			sum += Math.pow(d, digits);
			temp /= 10;
		}

		if (sum == num) {
			System.out.println(num + " is an armstrong number");
		} else {
			System.out.println(num + " is not an Armstrong number");
		}

	}
}
