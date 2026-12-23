package OOPS;

public class RaghuBank implements Bank{

	public static void main(String[] args) {
	
		RaghuBank rb=new RaghuBank();
		rb.savings();
		rb.credit();
		rb.loans();
		
		rb.insurance();
		
		Bank r=new RaghuBank();
		r.savings();
		r.loans();
		r.credit();
		

	}
	
	public void savings() {
		System.out.println("Savings");
	}
	public void credit() {
		System.out.println("Credit");
	}

	public void loans() {
		System.out.println("Loans");
		
	}
	
	public void insurance() {
		System.out.println("Insurance");
	}
	

}
