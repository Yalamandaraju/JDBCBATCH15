package jdbcb;

public class PrimeNumbers {
	public static void main(String[] args) {
		int s=5;
		int e=28;
		
		int q=100;
		for(int i=1;i<=q;i++) {
			if(e%i==0) {
				System.out.println("factors of number"+i);
			}
		}
	
	for(int i=s;i<=e;i++) {
		if(i%2==0) {
			System.out.println("even numbers");
			
		}
		
	}System.out.println("=====================");
		
		for(int i=s;i<=e;i++) {
		if(i%2==1) {
			System.out.println("odd numbers");
			
		}
		
		
	}
	
}
}
