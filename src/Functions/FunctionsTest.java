package Functions;

import OOPS.Child;

public class FunctionsTest extends Child {

	//Main Function
	public static void main(String[] args) {
		System.out.println("Main");
		
		FunctionExample fe=new FunctionExample();
		fe.add();
		
		printing();
		FunctionsTest.printing();
		
		
		FunctionsTest ft1=new FunctionsTest();
		FunctionsTest ft2=new FunctionsTest();
		FunctionsTest ft3=new FunctionsTest();
		
		ft1.print();
		ft2.print();
		ft3.print();
		
		ft1.printing();
		ft2.printing();
		ft3.printing();
		
		
	}
	
	public void print() {
		System.out.println("Print");
	}
	
	public static void printing() {
		System.out.println("Printing");
	}

}
