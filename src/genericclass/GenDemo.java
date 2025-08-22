package genericclass;

public class GenDemo {

	public static void main(String[] args) {
		
		Gen<String> g1= new Gen<>("durga");
		g1.show();
		System.out.println(g1.getOb());
		
		Gen<Integer> g2= new Gen<>(10);
		g2.show();
		System.out.println(g2.getOb());
		
		Gen<Double> g3= new Gen<>(10.5);
		g3.show();
		System.out.println(g3.getOb());
		
	}
}
