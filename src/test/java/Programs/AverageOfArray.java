package Programs;

public class AverageOfArray {

	public static void main(String[] args) {
		
		int arr[] = { 11, 22, 33, 44 };
		double sum = 0;
		double avg =0.0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
			avg=sum/arr.length;
		}
		System.out.println("Average of array : "+avg);

	}

}
