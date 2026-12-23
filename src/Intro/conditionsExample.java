package Intro;

public class conditionsExample {

	public static void main(String[] args) {
		
	int a=110;
	int b=20;
	int c=300;
	
	if(a>b) {
		System.out.println("a is greater "+a);
	}else {
		System.out.println("b is greater "+b);
	}
	
	if(a>b & a>c) {
		System.out.println("a is greatest "+a);
	}else if(b>c) {
		System.out.println("b is greatest "+b);
	}else {
		System.out.println("c is greatest "+c);
	}
	
		
	}

}
