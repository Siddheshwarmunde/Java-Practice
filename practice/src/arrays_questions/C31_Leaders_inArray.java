package arrays_questions;

public class C31_Leaders_inArray {
	public static void main(String[] args) {
		int[] arr = { 16, 17, 4, 3, 5, 2 };
		int maxFromRight = arr[arr.length - 1];
		System.out.println(maxFromRight);

		for (int i = arr.length - 2; i >= 0; i--) {
			if (arr[i] > maxFromRight) {
				System.out.println(arr[i]);
				maxFromRight = arr[i];
			}
		}
	}
}
