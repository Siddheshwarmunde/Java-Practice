package collection;

import java.util.SortedSet;
import java.util.TreeSet;

public class Sortedsetexample {
public static void main(String[] args) {
	
	SortedSet <Integer> sset = new TreeSet<>();
	
	sset.add(2);
	sset.add(9);
	sset.add(4);
	sset.add(1);
	sset.add(6);

	System.out.println(sset.tailSet(4));
	

}
}
