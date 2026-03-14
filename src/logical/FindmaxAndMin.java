package logical;

public class FindmaxAndMin {
public static void main(String[] args) {
	int arr[]= {12,9,27,34,25,7,15,55,5,3};
	int min=arr[0];
	int max=arr[0];
	for(int i=1;i<arr.length;i++) {
		if(min>arr[i]) {
			min=arr[i];
		}else if (max<arr[i]) {
			max=arr[i];
		}
	}
	System.out.println(min);
	System.out.println(max);
	
}
}
