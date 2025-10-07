package arrays_questions;

public class C28_Find_Max_Min {
	public static void main(String[] args) {
		int[] arr = { 10, 50, 20, 5, 100 };
		int max = arr[0], min = arr[0];

		for (int num : arr) {
			if (num > max)
				max = num;
			if (num < min)
				min = num;
		}

		System.out.println("Max : " + max);
		System.out.println("Min : " + min);
	}
}
