package Functional;

public interface callableTest {
public String call();

public static void main(String[] args) {
	callableTest ct=new callableTest() {
		
		@Override
		public String call() {
		
			return "call the value";
		}
	};
	   String s=ct.call();
	   System.out.println(s);
}
}
