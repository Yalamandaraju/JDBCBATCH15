package strams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import Functional.FunctionTest;

public class MethodReferenceTest {
     public static void main(String[] args) {
	List<Integer>list=Arrays.asList(12,13,2,6,4,8,10);
	           list.stream()
	           .filter(x->x%2==0)
	           .map(x->x+2)
	           .forEach(System.out::println);
	           
	           System.out.println("=================Using static methods=========");
	           //using lamda
	           
	           list.stream()
	           .filter(x->Reference.even(x))
	           .map(x->Reference.addition(x))
	           .forEach(System.out::println);
	           //Stream::
	           list.stream()
	           .filter(Reference::even)
	           .map(Reference::addition)
	           .forEach(System.out::println);
	           
	           System.out.println("============instance methods============");
	           Reference ref=new Reference();
	           //lambda
	           list.stream()
	           .filter(x->ref.odd(x))
	           .map(x->ref.multiply(x))
	           .forEach(System.out::println);
	           
	           //Stream::
	           
	           list.stream()
	           .filter(ref::odd)
	           .map(ref::multiply)
	           .forEach(System.out::println);
	           
	           
	           System.out.println("==============Arbitory Method reference=================");
	       List<String> list2 =  Arrays.asList("ramesh","suresh","somu","ramesh","somesh");
	                list2.stream()
	                .filter(x->x.contains("u"))
	                .map(x->x.toUpperCase())
	                .forEach(System.out::println);
	                
	                //Stream:: method Reference
	                list2.stream()
	                .filter(x->x.contains("u"))
	                .map(String::toUpperCase)
	                .forEach(System.out::println);
	                
	                System.out.println("================object References===============");
	                //Function<Integer, Student>fun=t->new Student(t);
	                Function<Integer, Student> fun=Student::new;
	                Student stu=fun.apply(100);
	                System.out.println(stu);
	                
	                
	                System.out.println("+==============reduce===============");
	                
	              int sum = list.stream().reduce((x,y)->x+y).get();
	              System.out.println(sum);
	              list.stream().reduce((x, y)->Integer.min(x, y)).get();
	              list.stream().reduce(Integer::max).get();
	                
	               
	                
	              
}
}
