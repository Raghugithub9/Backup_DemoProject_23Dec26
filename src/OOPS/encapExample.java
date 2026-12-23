package OOPS;

public class encapExample {

	protected int a;
	
	public static void main(String[] args) {
		
		encapExample e=new encapExample();
		e.Seta(234);
		int s=e.geta();
		System.out.println(s);

	}
	
	//Setter Method	- Assign
	public void Seta(int b) {
		a=b;
	}
	
	//Getter Method - Getting
	public int geta() {
		return a;
	}
	

}
