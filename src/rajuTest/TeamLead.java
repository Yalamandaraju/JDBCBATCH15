package rajuTest;

public interface TeamLead {
	public default void role() {
		System.out.println("Teamlead role");
	}
	public default void attence() {
		System.out.println(" TeamLead attendence hr");
	}
}
