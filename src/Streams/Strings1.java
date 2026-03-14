package Streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Strings1 {
public static void main(String[] args) {
	List<String>list=Arrays.asList("yes","bad","sai","babu","yaseen","nazeer");
	list.stream()
	.filter(x->x.length()==3 && x.length()==4)
	.map(x->x)
	.sorted()
	.forEach(System.out::println);
	List<String>list1=list.stream()	.filter(x->x.length()==3).map(x->x)	.sorted().collect(Collectors.toList());
	System.out.println(list1);
	
	System.out.println("===================max===================");
	int max=list.stream().mapToInt(x->x.length()).max().getAsInt();
	System.out.println(max);
	
	
	
	System.out.println("==============all match");
	boolean b=list.stream().allMatch(x->x=="u");
	System.out.println(b);
	
	System.out.println("==============any match");
	boolean b1=list.stream().anyMatch(x->x=="a");
	System.out.println(b1);
	 
	
	
	
}
}
