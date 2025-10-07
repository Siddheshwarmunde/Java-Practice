package number_questions;

public class C18_Factorial_Recursive {

	public static int FactoroalRec(int n) {
		if (n == 0)
			return 1;
		return n * FactoroalRec(n - 1);
	}

	public static void main(String[] args) {
		int num = 5;
		System.out.println("Recursive : " + FactoroalRec(num));
	}
}
