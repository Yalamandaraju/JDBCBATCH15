package futures;
                           //java8 features
public class Employee implements hr,Teamlead {
        // Diamond problem--backward compatibility
	//diamond problem both interfaces having same methods hr and teamlead
	@Override
	public String company() {
		return "infosis";
	}
	
	@Override
		public String role() {
			// TODO Auto-generated method stub
			return hr.super.role();
		}

	@Override
	public void attendance() {
		// TODO Auto-generated method stub
		//Teamlead.super.attendance();
		//hr.super.attendance();
		Teamlead.super.attendance();
		
	}

	@Override
	public void score() {
		// TODO Auto-generated method stub
		//Teamlead.super.score();
		hr.super.score();
	}

	@Override
	public void Creadits() {
		// TODO Auto-generated method stub
		hr.super.Creadits();
		Teamlead.super.Creadits();
	}

	public static void main(String[] args) {
		Employee em=new Employee();
		//System.out.println(em.company());
		//em.role();
		//em.attendance();
		//hr.location();
		//em.score();
		em.Creadits();
		em.Creadits();
		
	}

	
}

