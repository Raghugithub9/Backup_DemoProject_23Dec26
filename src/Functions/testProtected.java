package Functions;

import OOPS.encapExample;

public class testProtected {

	public static void main(String[] args) {
		
		testProtected tp=new testProtected();
		tp.testProtect();
		
		encapExample e=new encapExample();
		//System.out.println(e.a);
		
		e.Seta(34);
		int sum=e.geta();
		System.out.println(sum);

	}
	
	protected void testProtect() {
		System.out.println("Protected");
	}

}
