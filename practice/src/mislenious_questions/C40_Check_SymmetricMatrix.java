package mislenious_questions;

public class C40_Check_SymmetricMatrix {
	public static void main(String[] args) {
		int[][] matrix = { { 1, 2, 3 }, { 2, 5, 6 }, { 3, 6, 9 } };
		boolean symmetric = true;
		int n = matrix.length;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (matrix[i][j] != matrix[j][i]) {
					symmetric = false;
					break;
				}
			}
		}
		System.out.println(symmetric ? "symmetric" : "not symmetric");

	}
}
