package Programs;

public class AvgOfFirstHalfArray {
	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44 };
		double sum = 0;
		double avg = 0;
		for (int i = 0; i < arr.length/2; i++) {
			sum += arr[i];
		}
		avg = sum/(arr.length/2);
		System.out.println("avg of array : "+avg);

	}
}
