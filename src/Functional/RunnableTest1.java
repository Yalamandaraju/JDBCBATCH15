package Functional;

public class RunnableTest1 {
public static void main(String[] args) {
	Runnable r=new Runnable() {
		
		@Override
		public void run() {
			System.out.println("it doesnt return Anything");
			
		}
	};
	r.run();
	System.out.println("===========================");
Runnable r1=() ->
			System.out.println("it doesnt return Anything");
			
		
	r.run();
}
}
