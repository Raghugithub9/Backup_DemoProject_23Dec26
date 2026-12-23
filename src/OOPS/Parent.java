package OOPS;

public class Parent {

	public static void main(String[] args) {
		
		Parent p=new Parent();
		p.print();
		p.testParent();

	}
	
	public void print() {
		System.out.println("Parent Print");
	}
	public void testParent() {
		System.out.println("Test Parent");
	}

}
