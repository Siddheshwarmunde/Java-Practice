package string_questions;

public class C11_Remove_Space {
	public static void main(String[] args) {
		String str = "j  a    v    a     co    de";
		String result = str.replaceAll("\\s", "");
		System.out.println("without spaces : " + result);
	}
}
