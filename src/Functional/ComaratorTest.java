package Functional;

import java.util.Comparator;

public class ComaratorTest {
public static void main(String[] args) {
	Comparator<Integer>c=new Comparator<Integer>() {
		
		@Override 
		public int compare(Integer o1, Integer o2) {
			// TODO Auto-generated method stub
			return o1.compareTo(o2);
		}
	};
	Integer i=c.compare(100, 200);
	System.out.println(i);
	System.out.println("==============");
Comparator<Integer>c1=(Integer o1, Integer o2)-> o1.compareTo(o2);
		
	
	Integer i1=c1.compare(100, 200);
	System.out.println(i1);
}

}
