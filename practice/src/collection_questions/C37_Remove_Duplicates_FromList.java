package collection_questions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class C37_Remove_Duplicates_FromList {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 3, 1);
		HashSet<Integer> set = new HashSet<Integer>(list);
		System.out.println("Without duplicates : " + set);
	}
}
