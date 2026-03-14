package rajuTest;

import java.util.function.Consumer;

public class ConsumerTest {
public static void main(String[] args) {
	Consumer<String>c=new Consumer<String>() {
		
		@Override
		public void accept(String t) {
			System.out.println(t);
		}
	};
        c.accept("raju alla");
	
}
}
