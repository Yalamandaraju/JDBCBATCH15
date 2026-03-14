package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Employeedetails {
	
	int id;
	String name;
	 String dept;
	int age;
	long salary;
	
	public Employeedetails(int id, String name, String dept, int age, long salary) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.age = age;
		this.salary = salary;
		
	}
	@Override
	public String toString() {
		return "Employeedetails [id=" + id + ", name=" + name + ", dept=" + dept + ", age=" + age + ", salary=" + salary
				+ "]";
	}
	public static void main(String[] args) {
		Employeedetails es=new Employeedetails(1, "raju aala", "java", 24, 100000);
		Employeedetails es1=new Employeedetails(2, "yesu", "java", 25, 200000);
		
		Employeedetails es2=new Employeedetails(3, "babu", "java", 26, 300000);
		
		Employeedetails es3=new Employeedetails(4, "sai", "pyhon", 27, 400000);
		
		Employeedetails es4=new Employeedetails(5, "visnu", "python", 28, 500000);
		
		Employeedetails es5=new Employeedetails(6, "yaseen", "sql", 29, 600000);
		
		Employeedetails es6=new Employeedetails(7, "manjith", "sql", 11, 700000);
		
		Employeedetails es7=new Employeedetails(8, "navin", "html", 12, 800000);
		
		Employeedetails es8=new Employeedetails(1, "aala", "java", 13, 900000);
		
		Employeedetails es9=new Employeedetails(1, "bharath", "css", 14, 1000);
		
		Employeedetails es10=new Employeedetails(1, "nagendra", "python", 15, 2000);
		
	     List<Employeedetails>list=Arrays.asList(es,es1,es2,es3,es4,es5,es6,es7,es8,es9,es10);
	     list.stream()
	     .filter(x-> x.dept== "java")
	     .map(x->x.salary*1.5)
	     
	    .sorted()
	     
	    .forEach(x-> System.out.println(x));
	     List<Employeedetails> li=list.stream().collect(Collectors.toList());
	     System.out.println("Stream Details"+li);
	     
	     
	    List<Double>list1 =list.stream() .filter(x-> x.dept== "java").map(x->x.salary*1.5).sorted().collect(Collectors.toList());
         
	    System.out.println("=========max salary==========");
	    
	    Long l=list.stream().mapToLong(x->x.salary).max().getAsLong();
	    System.out.println("max salary"+l);
	    
	    System.out.println("===================find second salary==================");
	  list.stream()
	    .filter(x-> x.dept== "java")
	     .map(x->x.salary)
	     .limit(3)
	     .skip(1)
	      .forEach(System.out::println);
	 long l2 =list.stream().filter(x-> x.dept== "java").limit(3).skip(1).mapToLong(x->x.salary).max().getAsLong();
	    System.out.println("secondhightsalary"+l2);
	    
	    
	    
	    System.out.println("=======================================");
	    
	    list.stream()
	 
	    .map(x->x)
	    .forEach(System.out::println);
	}
	
	}
	
	
