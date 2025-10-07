package string_questions;

public class C01_ReverseString_WithoutReverse {
public static void main(String[] args) {
	String str = "siddheshwar";
	String rev = "";
	
	for(int i = str.length()-1; i >= 0; i--) {
		rev = rev + str.charAt(i);
	}
	
	System.out.println("original : " + str);
	System.out.println("reverse : " + rev
			);
}
}
