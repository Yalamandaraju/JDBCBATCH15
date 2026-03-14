package jdbcb;

public class Primenumbers1 {
public static void main(String[] args) {

	int s=10;
	int e=20;
	for(int i=s;i<e;i++) {	
		int fact=0;
		for(int j=2;j<=i;j++) {
			if(i%j==0) {
				fact++;
				
			}
		 }
	if(fact==1) {
		
		  System.out.println(i);
		}
	}
	
}

}

