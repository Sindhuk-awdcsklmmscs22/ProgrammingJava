package AssignmentPrograms;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class DuplicatesInArray {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,1,2,3,4,1,2,1};
		LinkedHashMap<Integer, Integer> hash = new LinkedHashMap<Integer, Integer>();
		for (int i = 0; i < arr.length; i++) {
			if (hash.containsKey(arr[i])) {
				hash.put(arr[i], hash.get(arr[i])+1);
			} else {
				hash.put(arr[i], 1);
			}
		}
		for (Entry<Integer, Integer> map : hash.entrySet()) {
			if (map.getValue()>1) {
				System.out.println(map.getKey());
			}
		}
	}
}
