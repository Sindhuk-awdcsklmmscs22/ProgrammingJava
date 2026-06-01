package Programs;

public class MinOfArray {

	public static void main(String[] args) {

//		2.    Find the min element from the given int array?
		int arr1[] = { 12, 33, 567, 85, 2, 9 };
		int smallest = arr1[0];
		for (int i = 1; i < arr1.length; i++) {
			if (arr1[i] < smallest) {
				smallest = arr1[i];
			}
		}
		System.out.println("Min element from array : " + smallest);
	}

}
