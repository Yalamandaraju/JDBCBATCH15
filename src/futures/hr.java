package futures;

import java.awt.DefaultFocusTraversalPolicy;

public interface hr {
public String company();

public default String role() {
	return "human resources";
	
}
public default void attendance() {
	System.out.println("hr team attendance must be 75%");
}
public static void location() {
   System.out.println("Banguluru");
}
public default void score() {
	System.out.println("100marks hr marks");
}
public default void Creadits() {
	System.out.println("Creadite Score is based on hr");
}

}
