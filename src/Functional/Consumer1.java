package Functional;

import java.util.function.Consumer;

public class Consumer1 {
public static void main(String[] args) {
	Consumer<Integer>li=t->{
	for(int i=0;i<=t;i++) {
		if(i%2==0) {
			System.out.println(i);	
		}
		
	}
	
	};
	li.accept(10);
}

}
