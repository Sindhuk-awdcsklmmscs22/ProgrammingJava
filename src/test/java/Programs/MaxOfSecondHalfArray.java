package Programs;

public class MaxOfSecondHalfArray {
	public static void main(String[] args) {

		int arr2[] = { 12, 33, 567, 85, 2, 9 };
		int max = arr2[arr2.length/2];
		for (int i = arr2.length/2; i < arr2.length; i++) {
			if (arr2[i] > max) {
				max = arr2[i];
			}
		}
		System.out.println("Max element from array : " + max);

	}
}
