package polymorphism;

public class methodoverloading{
	
		
	
		void dish() {
			System.out.println("methodoverloading : Idly");
			
		}
		
		void dish (String name) {
			System.out.println(name  + "Biriyani");
	    }
		
		void dish (String fname, String lname) {

			System.out.println(fname + lname);

	}		
	


}
