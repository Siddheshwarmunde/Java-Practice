package arrays_questions;

public class C33_Find_Odd_Even {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("Even  : ");

		for (int num : arr) {
			if (num % 2 == 0)
				System.out.println(num + " ");
		}

		System.out.println("\nOdd");
		for (int num : arr) {
			if (num % 2 != 0)
				System.out.println(num + " ");
		}

	}
}
