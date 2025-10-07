package mislenious_questions;

public class C39_SwapNumbers {
	public static void main(String[] args) {
		int a = 5, b = 3;
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("a = " + a + ", b = " + b);

	}
}
