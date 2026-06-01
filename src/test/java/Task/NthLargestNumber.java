package Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class NthLargestNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int[] arr = {1,4,99,8,45,62,45,77,99,345,876,431,902,666,123};
		
		Set<Integer> set = new TreeSet<Integer>();
		for (int i = 0; i < arr.length; i++) {
			set.add(arr[i]);
		}
		List<Integer> list = new ArrayList<Integer>(set);
		System.out.println("Enter index :");
		int index = sc.nextInt();
		
		int number = list.get(index);
		System.out.println(number);
		
		
	}

}
