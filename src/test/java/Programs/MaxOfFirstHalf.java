package Programs;

public class MaxOfFirstHalf {
	
	public static void main(String[] args) {

		int arr2[] = { 12, 33, 567, 85, 2, 9 };
		int n = arr2.length;
		int max = arr2[0];
		for (int i = 1; i < arr2.length/2; i++) {
			if (arr2[i] > max) {
				max = arr2[i];
			}
		}
		System.out.println("Max element from array : " + max);

	}
}
