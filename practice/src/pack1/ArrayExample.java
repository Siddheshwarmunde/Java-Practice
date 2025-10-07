package pack1;

public class ArrayExample {

	public static void main(String[] args) {
	
		 // dataType[] arrayName = new dataType[size];
		
	    // ex
		// int [] num = new int[5];
		// or
		// int [] numbers = {1,2,3,4,5};
		
		
		
//		🔷 Types of Arrays in Java
//		1. Single-Dimensional Array
//		2. Multi-Dimensional Array (2D, 3D, etc.)
//		3. Jagged Array (array of arrays)
		
		
	//	🔷 1. Single-Dimensional Array
	//	✅ Example:

		
	//	int [] marks = {23,12,54,66,73};
	//	for(int i : marks) {
	//		System.out.println("marks : " + i);
	//	}
	
//		System.out.println("-------------------------");
//		
//		int num [] = {33,44,55,66,77,88,99};
//		
//		for(int i = 0; i<num.length; i++) {
//			System.out.println("numbers are : " + i + " : " + num[i]);
//		}
//		
//		System.out.println(num.length);
		
		//🔷 2. Multi-Dimensional Array (2D)
		// ✅ Example:
//	
//		int [] [] matrix = {{1,2,3}, {4,5,6} };
//		
//		for(int i= 0; i<matrix.length; i++) {
//			for(int j = 0; j< matrix[i].length;  j++) {
//				System.out.print(matrix[i][j] + " ");
//			}
//			System.out.println();
//		}
		
		
		// simple array
//		int [] marks = {98,76,44,77,88};
//
//		for(int i =0; i<marks.length; i++) {
//			System.out.print(marks[i] + " ");
//		}
		
		
		// 2d array / multidimensional array
		
//		int [][] mat= {
//				{1,2,3},
//				{4,5,6},
//				{7,8,9}
//		};
//		
//	//	System.out.println(mat[1][2]);
//		
//		for  (int row = 0; row < mat.length; row++) {
//			for(int col = 0; col<mat[row].length; col++) {
//				System.out.print(mat[row][col] + " ");
//			}
//			System.out.println();
//		}
//		
		
		
		// 3. jagged arrray
		
		int [][] matrix = {
				{10,20,30,30,50},
				{60,80},
				{322,43,32},
				{32,434,244,284,24,24,2,42,4,254,25,24}
				
		};
		
	//	System.out.println(matrix[3][10]);
		
		for(int i = 0; i<matrix.length; i++) {
			for(int j = 0; j<matrix[i].length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

}}


