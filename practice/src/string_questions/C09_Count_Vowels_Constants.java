package string_questions;

public class C09_Count_Vowels_Constants {
	public static void main(String[] args) {
		String str = "education";
		str = str.toLowerCase();
		int vowels = 0, consonants = 0;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
				if ("aeiou".indexOf(ch) != -1) {
					vowels++;
				} else {
					consonants++;
				}
			}
		}

		System.out.println("vowels : " + vowels);
		System.out.println("consonts : " + consonants);
	}
}
