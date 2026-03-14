package logical;

import java.util.Arrays;

public class Angram {
public static void main(String[] args) {
	String name1="begin";
	String name2="being";
	if(name1.length()== name2.length()) {
	    char[] ch1 = name1.toCharArray();
	    char[] ch2=name2.toCharArray();
	
	     Arrays.sort(ch1);
	     Arrays.sort(ch2);
	     Boolean result =Arrays.equals(ch1, ch2);
	     if(result) {
		  System.out.println("it is a angram");
	     }
	    else {
		System.out.println("its not");
	    }
	}else {
		System.out.println("its not");
	}
}

}
