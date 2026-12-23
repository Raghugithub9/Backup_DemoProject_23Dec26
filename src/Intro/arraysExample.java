package Intro;

public class arraysExample {

	public static void main(String[] args) {
		
		//One Dimensional
		int a[]=new int[5];
		
		a[0]=10;
		a[1]=11;
		a[2]=12;
		a[3]=13;
		a[4]=14;
		
		System.out.println(a[2]);
		
		for(int b=0;b<5;b++) {
			System.out.println(a[b]);
		}
		
		
		//Two Dimensional	
						//rows columns
		int i[][]=new int[3][4];
		i[0][0]=10;
		i[0][1]=11;
		i[0][2]=12;
		i[0][3]=13;
		
		i[1][0]=20;
		i[1][1]=21;
		i[1][2]=22;
		i[1][3]=23;
		
		i[2][0]=30;
		i[2][1]=31;
		i[2][2]=32;
		i[2][3]=33;
		
		System.out.println(i[1][2]);
		
		for(int j=0;j<3;j++) {//j=0,1,2
			for(int k=0;k<4;k++) {//k=0,1,2,3 - k=0,1,2,3 - K=0,1,2,3
				System.out.print(i[j][k]+" ");
			}System.out.println();
		}
		
		
		

	}

}
