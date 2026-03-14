package Functional;
                         //java8 features
public class Test {
	//public Access modifiers
	//String-Return type
	//data-method name
	//input-parameters
	//{}- method body
	//return-return Statement
	//"Teja It"-return value
	
	
	
	
public String  data(String input) {
	return "Teja It"+input;
}
public static void main(String[] args) {
	Test t=new Test();
    String call =t.data("your java stop");
    System.out.println(call);
}
}
