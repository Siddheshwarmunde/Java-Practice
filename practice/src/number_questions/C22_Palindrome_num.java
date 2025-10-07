package number_questions;

public class C22_Palindrome_num {
	public static void main(String[] args) {
		int num = 121;
		int rev = 0, temp = num;

		while (temp > 0) {
			int d = temp % 10;
			rev = rev * 10 + d;
			temp /= 10;
		}
		if (rev == num) {
			System.out.println(num + " is palindrome");
		} else {
			System.out.println(num + " is not a palindrome");
		}
	}
}
