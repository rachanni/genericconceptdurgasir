package genericcollection;

import java.util.ArrayList;

public class GenericCollection {

	public static void main(String[] args) {
		
	
//	To hold only string type of objects. We can create generic version of collection.
//	for this collection, we can add only string type of objects. By mistake, if we are trying to
//	add any other type. Then will get compile time error.
	ArrayList<String> l= new ArrayList<>();
	l.add("durga");
	l.add("ravi");
	
//	The method add(String) in the type ArrayList<String> is not applicable for the arguments (Integer)
//	l.add(Integer.valueOf(10));
//	Hence, through generics we are getting type safety.

	
	l.add("shiva");
	
//	At the time of retrival, we are not required to perform type casting.
	String name1= l.get(0);
	String name2= l.get(1);
	String name3= l.get(2);
	
	
	
	
}
	
}
