package polymorphism;

public class methodoverriding extends methodoverloading {

	
	void dish() {
		System.out.println("methodoverriding : Veg soup");
		super.dish();
	
	}
	
	public static void main ( String [] args) {

		methodoverriding  order= new methodoverriding();
		
		order.dish();
		order.dish();

		
	}
	
	
	
}
