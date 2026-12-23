package OOPS;

public class Child extends Parent{

	public static void main(String[] args) {
	
		Child c=new Child();
		c.print();
		c.testchild();
		c.testParent();

	}

	public void print() {
		System.out.println("Child Print");
	}
	public void testchild() {
		System.out.println("Test Child");
	}
	
}
