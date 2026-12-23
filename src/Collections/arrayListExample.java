package Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class arrayListExample {

	public static void main(String[] args) {

	//ArrayList implements List Interface
	//Allow Duplicates
	//Index access
	//Order preserved
	
		List<Integer> ll=new LinkedList<>();
		ll.add(123);
		
		
	
		List<Integer> al=new ArrayList<>();
		al.add(10);//0th index
		al.add(11);
		al.add(14);
		al.add(13);
		al.add(131);
		al.add(132);
		al.add(133);
		al.add(13);
		al.add(13);
		al.add(14);//4th index
		
		System.out.println(al.get(2));
		System.out.println(al);
		
		al.remove(3);
		System.out.println(al);
		System.out.println("Size is "+al.size());
		
		for(int i=0;i<al.size();i++) {
			System.out.println(al.get(i));
		}
		System.out.println("*******************************");
		for(int ac:al) {
			System.out.println(ac);
			
		}
		
		
		
		
		

	}

}
