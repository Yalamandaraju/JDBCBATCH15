package jdbcb;

public class ArrayprimeNumber {
	public void Prime() {
		int arr[] = {1,2,3,4,5,6,7,8,9,11,13,15,17,19};
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]%2==0) {
				System.out.println(i);
			}
			
			//System.out.println(arr.length);
		}
	}
	public void evenNumbers() {
		int arr[] = {1,2,3,4,5,6,7,8,9,11,13,15,17,19};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println("even numbers:"+arr[i]);
			}
		}
	}
	public void oddNumbers() {
		int arr[] = {1,2,3,4,5,6};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==1) {
				System.out.println("odd numbers:"+arr[i]);
			}
		}
	}
	public void palindrome() {
		String name="welcome";
		String reverse="";
		for(int i=name.length()-1;i>=0;i--) {
			reverse=reverse+name.charAt(i);
			
		}
		System.out.println(reverse);	
		}
	public void equalsValues() {
		int arr[]= {1,2,3,4,5};
		int arr1[]= {}
	}
	
public static void main(String[] args) {
	ArrayprimeNumber a=new ArrayprimeNumber();
	a.Prime();
	//a.evenNumbers();
	//a.oddNumbers();
	//a.prime();
	a.palindrome();
}

     
}
