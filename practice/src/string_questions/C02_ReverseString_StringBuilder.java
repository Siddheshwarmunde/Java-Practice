package string_questions;

public class C02_ReverseString_StringBuilder {
public static void main(String[] args) {
	String str = "interview";
	
	StringBuilder sbr = new StringBuilder(str);
	System.out.println(sbr.reverse());
}
}
