package AssignmentPrograms;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class RemoveDuplicatesFromArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> larr = new ArrayList<Integer>();
		int arr[] = {1,2,3,1,2,3,4};
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		for(int i=0 ; i< arr.length ; i++ ) {
			larr.add(arr[i]);
		}
		for (int i = 0; i < larr.size(); i++) {
			set.add(larr.get(i));
		}
		System.out.println(set);
	}

}
