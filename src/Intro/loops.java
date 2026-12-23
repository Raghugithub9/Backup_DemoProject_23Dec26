package Intro;

public class loops {

	public static void main(String[] args) {
		
		
	//while loop
		int a=0;
		while(a<5) {//a=0,1,2,3,4
			System.out.println(a);
			a++;//a+1
		}
		
		for(int b=0;b<3;b++) {//b=0,1,2
			System.out.println("Value of b is "+b);
			for(int c=0;c<5;c++) {//c=0,1,2,3,4 - 0,1,2,3,4 - 0,1,2,3,4
				System.out.println("Value of c is "+c);
			}
		}
			
		
	}

}
