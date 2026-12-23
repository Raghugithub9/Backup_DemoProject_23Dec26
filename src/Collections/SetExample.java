package Collections;

import java.util.HashSet;
import java.util.Set;

public class SetExample {

	public static void main(String[] args) {
		//HashSet implements Set Interface
		//Duplicates Not allowed
		//No Index access
		//Order is not preserved
		
		Set<String> hs=new HashSet<>();
		hs.add("Testing");
		hs.add("Testing1");
		hs.add("Testing3");
		hs.add("Testing2");
		
		System.out.println(hs);
		hs.remove("Testing3");
		
		System.out.println(hs);
		for(String ac:hs) {
			System.out.println(ac);
			
		}
		
	}

}
