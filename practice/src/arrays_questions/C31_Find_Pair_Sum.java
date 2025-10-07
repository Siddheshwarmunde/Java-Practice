package arrays_questions;

public class C31_Find_Pair_Sum {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		int sum = 5; // 4,1 (4+1=5), 3,4 like this

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == sum) {
					System.out.println(arr[i] + ", " + arr[j]);
				}
			}
		}
	}
}
