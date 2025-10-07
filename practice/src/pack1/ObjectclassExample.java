package pack1;


	

public class ObjectclassExample {
	int id = 100;
	String name = "sam";

public String toString() {
	return "id" + " : "+ id + " " + "name : " + name;
}


	public static void main(String[] args) {
		ObjectclassExample s = new ObjectclassExample();
		System.out.println(s);
		
	}
}
