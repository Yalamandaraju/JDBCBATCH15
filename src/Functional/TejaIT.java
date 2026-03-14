package Functional;

@FunctionalInterface
public interface TejaIT {
public String tagline(String val);// we can't create same abstract methods why because it consider as a dublicate
                                   // we can create same  default methods


public static void main(String[] args) {  //anonumus inner type
	TejaIT t1=new TejaIT() {
		
		@Override
		public String tagline(String val) {
			
			return "Teja it".concat(" "+val);
		}
	};
	String tagline=t1.tagline("your java stop");
	System.out.println(tagline);
}

//lamda Functions

 //anonumus inner type
 //anonumus inner type
	TejaIT t1=   val ->//lamda Functions

	
			
			 "Teja it".concat(" "+val);
		
	
	String tagline=t1.tagline("your java stop");
	System.out.println(tagline);
}


