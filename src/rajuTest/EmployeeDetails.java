package rajuTest;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.Attributes.Name;
import java.util.stream.Collectors;

import Streams.Employeedetails;

public class EmployeeDetails {
int id;
String name;
String dept;
int age;
long salary;
public EmployeeDetails(int id, String name, String dept, int age, int salary) {
	super();
	this.id = id;
	this.name = name;
	this.dept = dept;
	this.age = age;
	this.salary = salary;
}

@Override
public String toString() {
	return "EmployeeDetails [id=" + id + ", name=" + name + ", dept=" + dept + ", age=" + age + ", salary=" + salary
			+ "]";
}

public static void main(String[] args) {
	EmployeeDetails e=new EmployeeDetails(1, "raju", "mech", 22, 10000);
	EmployeeDetails e1=new EmployeeDetails(2, "koti", "mech", 22, 10000);
	EmployeeDetails e2=new EmployeeDetails(3, "swamy", "mech", 22, 10000);
	EmployeeDetails e3=new EmployeeDetails(4, "venka", "mech", 22, 10000);
	EmployeeDetails e4=new EmployeeDetails(5, "prakash", "mech", 22, 10000);
	EmployeeDetails e5=new EmployeeDetails(6, "sajeev", "civil", 22, 20000);
	EmployeeDetails e6=new EmployeeDetails(7, "thimoti", "civil", 22, 20000);
	EmployeeDetails e7=new EmployeeDetails(8, "ganagama", "civil", 22, 20000);
	EmployeeDetails e8=new EmployeeDetails(9, "Ashok", "civil", 22, 20000);
	EmployeeDetails e9=new EmployeeDetails(10, "Ramya", "civil", 22, 20000);
 List<EmployeeDetails>list = Arrays.asList(e,e1,e2,e3,e4,e5,e6,e7,e8,e9);
                      list.stream()
                      .filter(x->x.dept.equals("mech"))
                      .map(x->x)
                      
                      .forEach(x->System.out.println(x));
                      List<EmployeeDetails>li=list.stream().filter(x->x.dept.equals("mech")).map(x->x).collect(Collectors.toList());
                     
                      System.out.println(li);
                      
                      System.out.println("==========================max Salary=======================");
                                   long max =list.stream().mapToLong(x->x.salary).max().getAsLong();
                                   System.out.println(max);
                                   
                                   System.out.println("===============min Salary=====================");
                                  long min =list.stream().mapToLong(x->x.salary).min().getAsLong();
                                  System.out.println(min);
                      
              System.out.println("============toMap=================");
               Map<Integer, String>map=list.stream().collect(Collectors.toMap(x->x.id, x->x.name));
               System.out.println(map);
               
               
               System.out.println("=============toset====================");
               list.stream()
               .map(x->x.salary)
               .distinct()
               .forEach(x->System.out.println(x));
             Set l  =list.stream().collect(Collectors.toSet());
             System.out.println(l);
               
 
	 
}
}
