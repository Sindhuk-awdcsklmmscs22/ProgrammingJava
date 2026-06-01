package ArrayPrograms;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PositionOfDuplicateInArrayWithHashMap {

	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 4, 1, 2, 2, 5, 4, 2 };
		LinkedHashMap<Integer, ArrayList> hash = new LinkedHashMap<Integer, ArrayList>();
		for (int i = 0; i < a.length; i++) {
			if (hash.containsKey(a[i])) {
				hash.get(a[i]).add(i);
			} else {
				hash.put(a[i], new ArrayList());
			}
		}
		// System.out.println(hash);
		for (Entry<Integer, ArrayList> map : hash.entrySet()) {
			if (map.getValue().size() > 0) {
				System.out.println(map.getKey() + "-" + map.getValue());
			}
		}
	}
}
