package Intro;

import Functions.FunctionExample;

public class VariablesExample {

	static int a=10;//global variable
	int i=11;
			
	
	public static void main(String[] args) {
		
		int b=20; //local variable
		System.out.println(b);
		System.out.println(a);
		
		VariablesExample ve=new VariablesExample();
		System.out.println(ve.i);
		
		FunctionExample fe=new FunctionExample();
		fe.add();
		

	}

	public void test() {
		int c=30; //local variable
		
		System.out.println("Test Method");
	}
	
}
