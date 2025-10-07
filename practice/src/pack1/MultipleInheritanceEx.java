package pack1;

public class MultipleInheritanceEx {

	public static void main(String[] args) {
		childss c1 = new childss();
		c1.showAnimal();
		c1.showCountry();
		
	}

}

interface Animals {
	public static final String AnimalName = "wolf";
	
	void showAnimal();
}

interface country{
	public static final String CountryName = "newzland";
	 
	void showCountry();
}
class childss implements Animals, country {
	
	public void showAnimal() {
		System.out.println("the name of animal is "+ AnimalName);
	}
	
	public void showCountry() {
		System.out.println("the name of country is "+ CountryName);
	}
}