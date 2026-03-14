package Streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StringStreamTest {
  public static void main(String[] args) {
	List<String> list=Arrays.asList("bag","ala","baa","cat","dog","elefent");
	           list.stream()
	           .filter(x->x.length()==3)
	           .map(x->x)
	           .sorted()
	           .forEach(x->System.out.println(x));
	           
	        list.stream().collect(Collectors.toList());
	        System.out.println("===========================");
	        long b  =list.stream().count();
	        System.out.println(b);
	        
	        System.out.println("++++++++++++All Any++++++++++++++");
	       boolean allmatch=list.stream().allMatch(x->x.length()<10);
	       System.out.println(allmatch);
	       System.out.println("=============non match=============");
	      boolean nonmatch=list.stream().noneMatch(x->x.length()==3);
	      System.out.println(nonmatch);
	      
	      System.out.println("==============AnyMatch===========");
	    
}
}
