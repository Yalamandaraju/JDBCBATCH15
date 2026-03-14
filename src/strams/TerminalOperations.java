package strams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class TerminalOperations {
public static void main(String[] args) {
	IntStream.range(0, 15).forEach(System.out::println);
	System.out.println("===========");
	IntStream.range(5, 20).parallel().forEach(System.out::println);
	
	IntStream.range(10, 20).parallel().forEachOrdered(System.out::println);
	
	System.out.println("============to Array===========");
	List<Integer>list=Arrays.asList(12,14,1,5,17,19);
       Object[] 	arr1=list.toArray();
       Object[] arr2=list.stream().toArray();
       Object[] arr3=list.stream().toArray(x->new Integer[x]);//same
       Object[] arr4= list.stream().toArray(Integer[]::new );//both same
}
}
