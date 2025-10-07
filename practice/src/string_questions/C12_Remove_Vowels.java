package string_questions;

public class C12_Remove_Vowels {
	public static void main(String[] args) {
		String str = " java code";
		String result = str.replaceAll("[a,e,i,o,u,A,E,I,O,U]", "");
		System.out.println("without vowels : " + result);
	}
}
