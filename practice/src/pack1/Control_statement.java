package pack1;

public class Control_statement {

	public static void main(String[] args) {
		// 1. if statement
		
		// a. check eligible for voting
		
		int age = 20;
		if(age >= 18 ) {
			System.out.println("a. eligible for voting, the age is : " + age);
		}
		
		// b. check number id odd or not
		
		int num = 21;
		if(num % 2 != 0) {
			System.out.println("b. number is odd : " + num);
		}
		
		// 2. if else statement
		
		// c. check  num,ber is positve or not
		
		int num1 = -164;
		if(num1 > 0) {
			System.out.println("c. number is positive");
		}else
        System.out.println("c. number is negative");
		
		// d. check adult minor
		
		int age1 = 12;
		if (age1 >= 18) {
			System.out.println("d. adult");
		}
		else
			System.out.println("d. minor");
		
		// 3. if , else if , else statement
		
		// e. check which number is bigger
		
		int a = 10;
		int b = 200;
		int c = 30;
		int d = 40;
		
		if (a > b && a>c && a> d) {
			System.out.println("e. a is greater : " + a);
		}
		else if (b>a && b>c && b>d) {
			System.out.println("e. b is greater : " + b);
		}
		else if(c >a && c>b && c>d) {
			System.out.println("e. c is greator : " + c);
		}
		else {
			System.out.println("e. d is greator");
		}
		
		// f. check grade
		
		int grade = 90;
		if(grade >= 90 && grade <= 100) {
			System.out.println("f. first class with divison : " + grade);
		}
		else if(grade >= 80 && grade < 90) {
			System.out.println("f. first class : " + grade);
		}
		else if (grade >= 60 && grade < 80) {
			System.out.println("f. second class : " + grade);
		}
		else if (grade >= 40 && grade < 60) {
			System.out.println("f. pass with third class : " + grade);
		}
		else if(grade > 100 || grade < 0) {
			System.out.println("f. invalid input");
		}
		
		else {
			System.out.println("f. fail : " + grade);
		}
		
		// 4. switch statement
		
		// g. check day
		
		int day = 3;
		switch(day) {
		case 1 : System.out.println("g. monday");
		break;
		case 2 : System.out.println("g. tuesday");
		break;
		case 3 : System.out.println("g. wensday");
		break;
		case 4 : System.out.println("g. thirsday");
		break;
		case 5 : System.out.println("g. friday");
		break;
		case 6 : System.out.println("g. saturday");
		break;
		case 7 : System.out.println("g. sunday");
		break;
		 default : System.out.println("g. invalid input");
		}
		
		
		//  h. print signal color
		
		String color = "amber";
		switch(color) {
		case "red" : System.out.println("h. stop");
		break;
		case  "amber" : System.out.println("h. ready to go");
		case "green" : System.out.println("h. go");
		
		}
		System.out.println("--------------------------------------------------");
		
		// 5. for loop statement
		
		// i. print numbers from 1 to 20
	
		for ( int i = 1; i <= 20; i++) {
			System.out.println("i. : "+ i);
		}
		
		System.out.println("--------------------------------------------------");
		
		// j. print odd number up to 20
		
		for(int j = 1; j<=20; j++) {
			if(j % 2 != 0)
			System.out.println("j. : " + j);
		}
		
		System.out.println("--------------------------------------------------");
		
		// k. print even number up to 20
		
		for(int k = 1; k <=20; k++) {
			if(k % 2 == 0)
				System.out.println("k . : "+ k);
		}
		
		System.out.println("--------------------------------------------------");
		
		// L. print number in line of 5 up to 50 , ex 5, 10 , 15..50
		
		for ( int l = 1; l <= 50; l++) {
			l+= 4; // l = l+4 = 1 + 4 = 5
			System.out.println("l. : " + l);
		}
		
		System.out.println("--------------------------------------------------");
		
		// m. print reverse number from 20 to 1
		
		for(int m = 20; m >= 1; m--) {
			System.out.println("m. : " + m);
		}
		
		System.out.println("--------------------------------------------------");
		
		// n . print even and odd number from 20 - 1
		
		for (int n = 20; n >= 1; n--) {
			if(n % 2 == 0)
			System.out.println( "n. even number : " + n  );
		}
		
		System.out.println("--------------------------------------------------");
		
		// 6. while loop
		
		// o. print numbers from 1 - 20
		// p. print odd numbers from 1 - 20
		// q. print even numbers from 1 - 10
		// r. print table of 21
		// s. print reverse number from 20 - 1
		// t. print reverse odd numbers from 20 - 1
		System.out.println("--------------------------------------------------");
		
		int i = 1;
		while(i <= 20) {
			
			System.out.println(i);
			i++;
		}
		
		System.out.println("--------------------------------------------------");
		
		int j = 1;
		while(j<=20) {
			if(j % 2 != 0)
			System.out.println(j);
			j++;
		}
		
		System.out.println("--------------------------------------------------");
		
		int k = 1;
		while(k <= 20) {
			if(k % 2 == 0)
			System.out.println(k);
			k++;
		}
		
		System.out.println("--------------------------------------------------");
		
		int z = 1;
		while(z <= 210) {
			z+=20;
			System.out.println(z);
			z++;
		}
		
		System.out.println("--------------------------------------------------");
		
		int v = 20;
		while(v >= 1) {
			System.out.println(v);
			v--;
		}

		System.out.println("--------------------------------------------------");
		
		int w = 20;
		while(w >= 1) {
			if(w % 2 != 0)
			System.out.println(w);
			w--;
		}
		
		System.out.println("--------------------------------------------------");
		
		
		// 7. do while loop
		
				// o. print numbers from 1 - 20
				// p. print odd numbers from 1 - 20
				// q. print even numbers from 1 - 10
				// r. print table of 21
				// s. print reverse number from 20 - 1
				// t. print reverse odd numbers from 20 - 1
		
		int a1 = 1;
		
		do{
		 System.out.println(a1);
			a1++;
			
		}while(a1 <= 20);
		
		System.out.println("--------------------------------------------------");
		
		int a2 = 1;
		do {
			if(a2 % 2 != 0)
			System.out.println(a2);
			a2++;
			
		}while(a2 <= 20);
		
		System.out.println("--------------------------------------------------");
		
		int a3 = 1;
		do {
			if(a3 % 2 == 0)
			System.out.println(a3);
			a3++;
			
		}while(a3 <= 20);
		
		System.out.println("--------------------------------------------------");
		
		
		// print table of 19
		int a4 = 1;
		do {
			a4+=18; // a4 = a + 18 = 1 + 18 = 19
			System.out.println(a4);
			a4++;
		}while(a4 <= 190);
		
		System.out.println("--------------------------------------------------");
		
		int a5 = 20;
		do {
			System.out.println(a5);
			a5--;
			
		}while(a5 >= 1);
		
		System.out.println("--------------------------------------------------");
		
		int a6 = 20;
		do {
			if(a6 % 2 == 0)
		System.out.println(a6);	
		a6--;
		}while(a6 >= 1);
		
		System.out.println("--------------------------------------------------");
	}

}
