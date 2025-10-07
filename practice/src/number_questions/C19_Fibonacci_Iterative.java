package number_questions;

public class C19_Fibonacci_Iterative {
	public static void main(String[] args) {
		int n = 5;
		int a = 0, b = 1;

		System.out.println("Fibonacci : " + a + " " + b);

		for (int i = 2; i <= n; i++) {
			int c = a + b;
			System.out.println(" " + c);
			a = b;
			b = c;
		}
	}
}
