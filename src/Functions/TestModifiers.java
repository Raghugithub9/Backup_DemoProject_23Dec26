package Functions;

public class TestModifiers {

	public static void main(String[] args) {
		FunctionExample fe=new FunctionExample();
		fe.add();
		
		privateTest pt=new privateTest();
		//pt.testPrivate();
		
		defaultTest dt=new defaultTest();
		dt.testDefault();
		
		testProtected tp=new testProtected();
		tp.testProtect();


	}

}
