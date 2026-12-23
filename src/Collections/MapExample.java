package Collections;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class MapExample {

	public static void main(String[] args) {

		//Key value pair
		//Key has to be unique
		//Value can be duplicate
		Map<String,Integer> ht=new Hashtable<>();
		
		Map<String,Integer> hm=new HashMap<>();
		hm.put("Maths", 99);
		hm.put("Science", 90);
		hm.put("Social", 91);
		hm.put("English", 92);
		hm.put("Hindi", 93);
		
		System.out.println(hm.get("Maths"));
		
		for(Map.Entry m:hm.entrySet()) {
			System.out.println(m.getKey()+" "+m.getValue());
		}
		
		
		
		
		

	}

}
