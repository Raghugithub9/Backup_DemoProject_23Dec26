package Intro;

import Functions.FunctionExample;
import Functions.defaultTest;
import Functions.privateTest;
import Functions.testProtected;

public class TestModifiers extends testProtected{

	public static void main(String[] args) {
		FunctionExample fe=new FunctionExample();
		fe.add();
		
		privateTest pt=new privateTest();
		//pt.testPrivate();
		
		defaultTest dt=new defaultTest();
		//dt.testDefault();
		
		testProtected tp=new testProtected();
		//tp.testProtect();
		
		TestModifiers tm=new TestModifiers();
		tm.testProtect();


	}

}
