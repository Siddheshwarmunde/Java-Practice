package pack1;

public class Constructor {
	
	Constructor(){
		System.out.println("i am constructor"); // Constructor get called automatically when we create object
	}                                           // don't have return type
	                                           // if we dont create constructor it automatially crate one
	                                           // default empty constructor

	void test () {
		System.out.println("i am method");
	}
	
	public static void main(String[] args) {
		Constructor C1 = new Constructor();
	//	Constructor C2 = new Constructor();
		
		C1.test(); // you need to call expecitaly

	}

}

// why we create or need of constructor
// ---> suppose there is a part of code that you want to execute whenever the object is created

// ex of a swiggy
// whenever you order above 500 then delivery will be free - constructor & called automatically
// there is coupon of 10% - method & need to called explicitly



/*
 * 
 * ✅ 1. Default Constructor
 * class Car {
    Car() {
        System.out.println("Car object created");
    }

    public static void main(String[] args) {
        Car c1 = new Car();  // calls default constructor
    }
}

 * 
 * 
 * ✅ 2. Parameterized Constructor
java
Copy
Edit
class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println(name + " is " + age + " years old.");
    }

    public static void main(String[] args) {
        Student s1 = new Student("Raj", 22);
        s1.display();
    }
}
Explanation:

Student(String n, int a) is a constructor that takes values.

Used to initialize object with custom values.


 * 
 * ✅ 3. Constructor Overloading
java
Copy
Edit
class Box {
    int length, width;

    Box() {
        length = 0;
        width = 0;
    }

    Box(int l, int w) {
        length = l;
        width = w;
    }

    void area() {
        System.out.println("Area: " + (length * width));
    }

    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(5, 10);
        b1.area();
        b2.area();
    }
}
Explanation:

Overloading means multiple constructors with different parameters.

Java decides which one to use based on the arguments.

✅ 4. Copy Constructor (Manual in Java)
java
Copy
Edit
class Employee {
    String name;
    int salary;

    Employee(String n, int s) {
        name = n;
        salary = s;
    }

    // Copy constructor
    Employee(Employee e) {
        name = e.name;
        salary = e.salary;
    }

    void show() {
        System.out.println(name + " earns " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Amit", 50000);
        Employee e2 = new Employee(e1);  // copy constructor
        e2.show();
    }
}
Explanation:

Java doesn't have a built-in copy constructor, but you can create one manually.

Used to create a copy of an object.

✅ 5. Constructor with this Keyword
java
Copy
Edit
class Book {
    String title;
    int price;

    Book(String title, int price) {
        this.title = title;  // refers to current object's title
        this.price = price;
    }

    void show() {
        System.out.println("Book: " + title + ", Price: " + price);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", 300);
        b1.show();
    }
}
Explanation:

this keyword is used to differentiate between class variables and parameters with same name.
 * 
 */

