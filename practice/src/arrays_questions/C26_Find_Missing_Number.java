package arrays_questions;

public class C26_Find_Missing_Number {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 5, 6, 7, 8 }; // 4 missing
		int n = arr.length + 1; // one missing number
		int expectedSum = n * (n + 1) / 2;

		int actualSum = 0;
		for (int num : arr) {
			actualSum += num;
		}

		int missing = expectedSum - actualSum;
		System.out.println("Missing number is : " + missing);
	}
}
