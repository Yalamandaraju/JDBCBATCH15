package strams;

import java.util.Arrays;

public class FindovowlesAndConstands {
public static void main(String[] args) {
	String name="yourjavastop";
	int count=0;

	for(int i=0;i<=name.length();i++)
	{  
		  
		 char ch=name.charAt(i);
		 if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'||ch=='u') {
			 if(count==0) {
				 System.out.println("vowles::"+ch); 
				 count++;
			 }
			 else {
				 System.out.print(","+"vowles::"+ch);
				 count++;
			 }
			 
		 }
		
		 else if(ch!='a'|| ch!='e'|| ch!='i'|| ch!='o'||ch!='u') {
			 System.out.println("its not vowles"+ch);
		 }
		 
	          
	             
	}
	System.out.println(count);

}
}
