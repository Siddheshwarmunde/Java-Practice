package string_questions;

public class C03_ReverseString_char {
public static void main(String[] args) {
	String str = "java";
	char [] arr = str.toCharArray();
	String rev = "";
	
	for(int i = arr.length-1; i >= 0; i--) {
		rev = rev + arr[i];
	}
	
	System.out.println("original : " + str);
	System.out.println("reveres : " + rev);
}
}
