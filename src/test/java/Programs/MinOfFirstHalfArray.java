package Programs;

public class MinOfFirstHalfArray {

	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44 ,55,99};
		int sum = 0;
		int min = arr[0];
		for (int i = 0; i < arr.length/2; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}	
		}
		System.out.println("min of array : "+min);
	}

}
