package communicationwithnongenericcode;

import java.util.ArrayList;

public class Test {

	
	public static void main(String[] args) {
		
		ArrayList<String> l= new ArrayList<>();
		l.add("durga");
		l.add("ravi");
		
//		l.add(Integer.valueOf(10));
		m1(l);
		System.out.println(l);
//		l.add(10.5);
	}
	
	public static void m1(ArrayList l) {
		
		l.add(10);
		l.add(10.5);
		l.add(true);
	}
}
