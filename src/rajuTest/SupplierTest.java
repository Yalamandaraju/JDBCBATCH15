package rajuTest;

import java.util.function.Supplier;

public class SupplierTest {
public static void main(String[] args) {
	Supplier<String>s=new Supplier<String>() {
		
		@Override
		public String get() {
		
			return "raju is a good Friend";
		}
	};
	String onj=s.get();
	System.out.println(onj);
}
}
