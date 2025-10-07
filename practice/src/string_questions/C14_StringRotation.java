package string_questions;

public class C14_StringRotation {
	public static void main(String[] args) {
		String str1 = "ABCD";
		String str2 = "CDAB";

		if (str1.length() == str2.length() && (str1 + str2).contains(str2)) {
			System.out.println("Rotation");
		} else {
			System.out.println("Not a Rotation");
		}
	}
}
