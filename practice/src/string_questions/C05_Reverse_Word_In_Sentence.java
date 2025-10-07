package string_questions;

public class C05_Reverse_Word_In_Sentence {

public static void main(String[] args) {
	String sentence = "hi i am siddheshwar munde";
	String [] words = sentence.split(" ");
	String rev = "";
	
	for(int i = words.length-1; i >= 0; i--) {
		rev = rev + words[i]+ " ";
	}
	System.out.println(rev);
}
}
