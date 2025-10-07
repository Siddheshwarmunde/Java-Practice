package mislenious_questions;

import java.util.Random;

public class C41_Genrate_Random_Number {
	public static void main(String[] args) {
		Random rand = new Random();
		System.out.println("Random numbers : ");

		for (int i = 0; i < 5; i++) {
			System.out.println(rand.nextInt(100)); //
		}

	}
}
