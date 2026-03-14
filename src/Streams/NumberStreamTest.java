package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NumberStreamTest {
public static void main(String[] args) {
List<Integer>list=Arrays.asList(12,3,7,9,13,11,18,19,13,87,56,45,34,1,2,9,18,13,15);
           list.stream()
           .filter(x->x%2==0)//to apply Condition
            .map(x->x*2)           //to apply logic
                             //to remove dublicate values
           
           .forEach(x->System.out.println(x)); 
           
          System.out.println("==========================");
          
           list.stream().forEach(x->System.out.print(x));
    	list.stream().filter(x->x%2!=0).collect(Collectors.toList());
    	System.out.println("++++++++++++++++++++++MIN+++++++++++++++++");
    	  int min=list.stream().mapToInt(x->x).min().getAsInt();
    	   System.out.println(min);
    	   
    	   System.out.println("=============max============");
    	   int max=list.stream().mapToInt(x->x).max().getAsInt();
    	   System.out.println(max);
    	   
    	   System.out.println("================count=================");
    	   list.stream().count();
    	   
    	   System.out.println("================match oprtations 1.anymatch================");
    	  boolean b =list.stream().anyMatch(x->x==2);
    	  System.out.println(b);
    	  
    	  System.out.println("===============All Any");
    	  boolean allmatch=list.stream().allMatch(x->x<100);
    	  System.out.println(allmatch);
    	  
    	  System.out.println("===========nonmatch===========");
    	 boolean nonmatch= list.stream().noneMatch(x->x==2);
    	 System.out.println(nonmatch);
    	  System.out.println("==============find Any============");
    	  Optional<Integer> li=list.stream().findAny();
    	  System.out.println(li.get());
    	  
}
}
