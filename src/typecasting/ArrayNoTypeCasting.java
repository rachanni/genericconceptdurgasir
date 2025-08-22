package typecasting;

public class ArrayNoTypeCasting {

	
	public static void main(String[] args) {
		
		String []s= new String[10000];
		s[0] = "durga";
		
//		if we try to add any other type then compiler will give error.
		
//		Type mismatch: cannot convert from int to String
//		s[1]= 1000;
		
//		At the time of retrival, no type casting is required
		String name1= s[0];
		System.out.println(name1);
	}
}
