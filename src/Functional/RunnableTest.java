package Functional;

public interface RunnableTest {
public void run() ;

public static void main(String[] args) {
	RunnableTest rt=new RunnableTest() {
		
		@Override 
		public void run() {
			System.out.println("run doesnt provide anything");
			
		}
	};
	rt.run();
}
	

}
