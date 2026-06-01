package Programs;

import java.util.Arrays;

public class SumOfArray {

	public static void main(String[] args) {

//		1.    Find the sum of all given elements from an int array?
		int arr[] = { 11, 22, 33, 44 };
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		System.out.println("sum of array : "+sum);

	}
}
