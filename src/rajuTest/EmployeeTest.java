package rajuTest;

public class EmployeeTest implements HrTest,TeamLead {

	@Override
	public void role() {
		// TODO Auto-generated method stub
		HrTest.super.role();
		HrTest.super.attence();
	}

	@Override
	public void attence() {
		
		TeamLead.super.attence();
	}
	public static void main(String[] args) {
		EmployeeTest e=new EmployeeTest();
		e.role();
		e.attence();
	}

}
