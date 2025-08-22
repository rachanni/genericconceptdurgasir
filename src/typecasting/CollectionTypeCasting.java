package typecasting;

import java.util.ArrayList;

public class CollectionTypeCasting {

	public static void main(String[] args) {
		
//		Raw type collection -> It can hold any type of object
		ArrayList l= new ArrayList();
		
		l.add("durga");
		l.add("ravi");
		l.add(Integer.valueOf(10));
		
//		At the retrival compulsory we have to Typecast, otherwise we will get error.
//		Type mismatch: cannot convert from Object to String
//		String name1= l.get(0);
		
		String name1= (String)l.get(0);
		String name2= (String)l.get(1);
		
//		At index 2, value is integer but we have typecasted to String
//		so we will get RE: java.lang.ClassCastException
//		Runtime Exception is costlier than compile type exception.
//		so we have to avoid it.
//		And we can avoid it by making collection generic.
		String name3= (String)l.get(2);
		
		
		
	}
}
