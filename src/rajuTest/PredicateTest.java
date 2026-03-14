package rajuTest;

import java.util.function.Predicate;

public class PredicateTest {
public static void main(String[] args) {
	Predicate<Integer>c=new Predicate<Integer>() {
		
		@Override
		public boolean test(Integer t) {
			
			
			return t%2==0;
		}
	};
      boolean result	=c.test(10);
      System.out.println(result);
}
}
