package Functional;

import java.util.function.Supplier;

public class SupplierTest {
	public static void main(String[] args) {
	Supplier<Integer>s=new Supplier<Integer>() {
		
		@Override
		public Integer get() {
	
			return 7*5;
		}
	};	
	System.out.println(s.get());
	System.out.println("+++++++++++++++++++");
	
Supplier<Integer>s1= ()->
	
		 7*5;
		
	
	System.out.println(s.get());
		
}
}
