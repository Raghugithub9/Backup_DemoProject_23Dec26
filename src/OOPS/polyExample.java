package OOPS;

public class polyExample {

	public static void main(String[] args) {
	
		polyExample p=new polyExample();
		p.add();
		p.add("Test");
		p.add(12,23);

	}
	
	public void add() {
		System.out.println("Addition");
	}

	public void add(String st) {
		System.out.println("Addition "+st);
	}
	
	public void add(int a,int b) {
		System.out.println("Addition "+(a+b));
	}
}
