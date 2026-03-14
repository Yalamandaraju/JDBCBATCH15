package Functional;

public interface Razopay {
public String  payment();


public static void main(String[] args) {
	Razopay r=new Razopay() {
		
		@Override
		public String payment() {
			
			return "payment success";
		}
	};
	    String st= r.payment();
	    System.out.println(st);
	    System.out.println("+++++++++++++++++++++++++++++++");
	    
	    Razopay r1= () ->
				
				"payment success";
		    String st1= r.payment();
		    System.out.println(st1);
}
}
