package Programs;

public class SumOfHalfArray {

	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44 ,55,11};
		int sum = 0;
		for (int i = 0; i < arr.length/2; i++) {
			sum += arr[i];		
		}
		System.out.println("sum of array : "+sum);
	}

}
