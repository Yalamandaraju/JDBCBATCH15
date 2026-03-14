package Streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StudentDetails {
  int id;
  String name;
  int Study;
  int marks;
  String Section;
  public StudentDetails(int id, String name, int study, int marks, String section) {
	super();
	this.id = id;
	this.name = name;
	Study = study;
	this.marks = marks;
	Section = section;
	
}
  



 @Override
public String toString() {
	return "StudentDetails [id=" + id + ", name=" + name + ", Study=" + Study + ", marks=" + marks + ", Section="
			+ Section + "]";
}




 public static void main(String[] args) {
	StudentDetails sd1=new StudentDetails(1, "balaji", 10, 50, "A");
	StudentDetails sd2=new StudentDetails(2, "gopi", 10, 40, "A");
	StudentDetails sd3=new StudentDetails(3, "pachadi", 10, 30, "A");
	StudentDetails sd4=new StudentDetails(4, "saidha", 10, 40, "A");
	StudentDetails sd5=new StudentDetails(5, "Ameer", 10, 50, "A");
	StudentDetails sd6=new StudentDetails(6, "vamsi", 10, 20, "A");
	StudentDetails sd7=new StudentDetails(7, "uma", 10, 50, "A");
	StudentDetails sd8=new StudentDetails(8, "saraswathi", 9, 50, "B");
	StudentDetails sd9=new StudentDetails(9, "venkat", 9, 50, "B");
	StudentDetails sd10=new StudentDetails(10, "koti", 9, 50, "B");
	StudentDetails sd11=new StudentDetails(11, "lakshman", 9, 50, "B");
	StudentDetails sd12=new StudentDetails(12, "puli", 9, 50, "B");
	StudentDetails sd13=new StudentDetails(13, "charan", 9, 50, "B");
	StudentDetails sd14=new StudentDetails(14, "srinu", 9, 50, "B");
	StudentDetails sd15=new StudentDetails(15, "nani", 8, 50, "c");
	StudentDetails sd16=new StudentDetails(16, "pilips", 8, 50, "c");
	StudentDetails sd17=new StudentDetails(17, "arivindu", 8, 50, "c");
	StudentDetails sd18=new StudentDetails(18, "kothi", 8, 50, "c");
	  List<StudentDetails> st =Arrays.asList(sd1,sd2,sd3,sd4,sd5,sd6,sd7,sd8,sd9,sd10,sd11,sd12,sd13,sd14,sd15,sd16,sd17,sd18);
	                          st.stream()
	                          .filter(x-> x.Section=="A")
	                          .map(x->x.marks*2)
	                          .distinct()
	                        
                               .forEach(x->System.out.println(x));
	                          
	                      List<Integer> list =st.stream().filter(x-> x.Section=="A").map(x->x.marks*2).collect(Collectors.toList());
	                      System.out.print("section A marks doubled ::"+list);
	    
	                               st.stream()
	                               .filter(x-> x.Section=="B")
	                               .map(x->x.marks*2)
	                               .forEach(x->System.out.println(x));
	                               List<Integer>  li1 = st.stream() .filter(x-> x.Section=="B") .map(x->x.marks*2).collect(Collectors.toList());
	                               System.out.println("Section B score::"+li1);
	                
	                
	                
}
}
