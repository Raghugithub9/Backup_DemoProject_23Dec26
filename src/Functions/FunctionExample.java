package Functions;

public class FunctionExample {

	public static void main(String[] args) {
		
		FunctionExample fe=new FunctionExample();
		fe.add();
		fe.add();
		fe.add();
		
		fe.addition(10, 20);
		fe.addition(345, 222);
		fe.addition(333, 224334);
		
		int sum=fe.adds(12, 23);
		System.out.println("Sum is "+sum);
		
	}
	
	//Function without Parameter
	public void add() {
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}

	//Functions with Parameter
	public void addition(int i,int j) {
		int k=i+j;
		System.out.println(k);
	}
	
	//Function with return type
	public int adds(int l,int m) {
		int s=l+m;
		return s;
	}
	
}
