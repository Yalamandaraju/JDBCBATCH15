package Functional;

import java.util.function.Predicate;

public class PredicateTest {
public static void main(String[] args) {
	Predicate<Integer>p=new Predicate<Integer>() {
		
		@Override
		public boolean test(Integer t) {
		
			return 10/5==2;
		}
	};
	 boolean result= p.test(100);
	System.out.println(result);
	System.out.println("++++++++++++++++++++++++");
Predicate<Integer>p1= t->
		
			 10/5==2;
	
	
	 boolean result1= p1.test(100);
	System.out.println(result1);
}
}
