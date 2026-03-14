package jdbcb;

public class Prime {
	public static void main(String[] args) {
		int s=17;
		int count=0;
		for(int i=1;i<=s;i++) {
			if(s%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("prime numbers");
		}else {
			System.out.println("not prime numbers");
		}
	}

}
