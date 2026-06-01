package Programs;

import java.util.Arrays;

public class SecondMaxInArray {

	public static void main(String[] args) {
//		5.    Find the 2nd max element from the given int array?
		int arr4[] = { 12, 33, 56, 85, 2, 9 };
		int length = arr4.length;
		Arrays.sort(arr4);

		System.out.println("Second max element: " + arr4[length - 2]);
	}

}
