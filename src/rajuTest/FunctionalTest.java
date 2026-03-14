package rajuTest;

import java.util.function.Function;

public class FunctionalTest {
public static void main(String[] args) {
	Function<String, Integer>c=new Function<String, Integer>() {
		
		@Override
		public Integer apply(String t) {
			System.out.println(t);
			
			return 2+2;
		}
	};
	int obj=c.apply("content mikilu");
	System.out.println(obj);

	
}
}
