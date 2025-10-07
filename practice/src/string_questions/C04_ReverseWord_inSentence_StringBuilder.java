package string_questions;

public class C04_ReverseWord_inSentence_StringBuilder {
	public static void main(String[] args) {
		String sentence = "java is fun";
		String[] words = sentence.split(" ");
		StringBuilder result = new StringBuilder();

		for (String word : words) {
			StringBuilder rev = new StringBuilder(word).reverse();
			result.append(rev).append(" ");
		}

		System.out.println(result.toString().trim());
	}
}
