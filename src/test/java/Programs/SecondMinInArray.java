package Programs;

import java.util.Arrays;

public class SecondMinInArray {

	public static void main(String[] args) {

		// 4. Find the 2nd min element from the given int array?

		int arr3[] = { 12, 33, 567, 85, 2, 9 };

		Arrays.sort(arr3);

		System.out.println("Second smallest element: " + arr3[1]);

	}

}
