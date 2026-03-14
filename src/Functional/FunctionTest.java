package Functional;

import java.util.function.Function;

public class FunctionTest {
public static void main(String[] args) {
	Function<String, Integer>f=new Function<String, Integer>() {
		
		@Override
		public Integer apply(String t) {
		int i=10;
		int j=20;
		int k=i+j;
			return k ;
			}
	};
	Integer s=f.apply("kumar");
	System.out.println(s);
	System.out.println("==========================");
Function<String, Integer>f1= t-> 
		
			 t.length() ;
			
	
	Integer s1=f1.apply("kumar");
	System.out.println(s1);
}
}
