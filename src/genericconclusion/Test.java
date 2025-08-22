package genericconclusion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		
//		List -> Base type
//		String -> Parameter type
//		Polymorphism concept applicable for the base type but not for the parameter type
//		List is holding ArrayList object.
		List<String>l = new ArrayList<>();
//		Collection is holding ArrayList object
		Collection<String> c= new ArrayList<>();
		
//		Now try to apply polymorphism for Parameter type
//		Object -> Parent
//		String -> Child
//		CE: Type mismatch: cannot convert from ArrayList<String> to ArrayList<Object>
//		ArrayList<Object> al= new ArrayList<String>();
		
//		For the type parameter parameter, we can provide any class or interface name
//		but not primitive.
//		ArrayList<int> x= new ArrayList<>();
		
		
	}
}
