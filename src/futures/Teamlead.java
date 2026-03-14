package futures;

public interface Teamlead {
public String company() ;

public default String role() {
	return "human resources";
}
public default void attendance() {
	System.out.println("TeamLead attendance must be 75%");
}
public static void location() {
	   System.out.println("Banguluru");
	}
public default void score() {
	System.out.println("200marks in Teamlead");
}
public default void Creadits() {
	System.out.println("Creadite Score is based on Teamlead");
}
}
