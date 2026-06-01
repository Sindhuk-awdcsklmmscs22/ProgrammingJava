package AssignmentPrograms;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class UniqueAndDuplicatesInArrayList {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,1,2,3,4};
		ArrayList<Integer> arrl = new ArrayList<Integer>();
		LinkedHashMap<Integer, Integer> hash = new LinkedHashMap<Integer, Integer>();
		for (int i = 0; i < arr.length; i++) {
			arrl.add(arr[i]);
		}
		for (int i=0 ; i<arrl.size() ; i++) {
			if (hash.containsKey(arrl.get(i))) {
				hash.put(arrl.get(i), hash.get(arrl.get(i))+1);
			} else {
				hash.put(arrl.get(i), 1);
			}
		}
		System.out.println(hash);
		System.out.println("Unique from arrayList : ");
		for (Integer i : hash.keySet()) {
			if (hash.get(i)==1) {
				System.out.println(i);
			}
		}
		System.out.println("Duplicates from arrayList : ");
		for (Integer i : hash.keySet()) {
			if (hash.get(i)>1) {
				System.out.println(i);
			}
		}

	}

}
