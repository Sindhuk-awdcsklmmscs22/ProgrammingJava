package Programs;

public class MaxOfArray {

	public static void main(String[] args) {

//		3.    Find the max element from the given int array?
		int arr2[] = { 12, 33, 567, 85, 2, 9 };
		int n = arr2.length;
		int max = arr2[0];
		for (int i = 1; i < arr2.length; i++) {
			if (arr2[i] > max) {
				max = arr2[i];
			}
		}
		System.out.println("Max element from array : " + max);

	}

}
