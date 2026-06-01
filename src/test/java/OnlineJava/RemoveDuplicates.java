package OnlineJava;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 10, -2, 10, 40, -2, 30 };
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			int value = arr[i];
			if (value!=-1) {
				for (int j = i + 1; j < arr.length; j++) {
					if (value == arr[j]) {
						count++;
						arr[j] = -1;
					}
				}
			}
		}
		int[] unq = new int[arr.length-count];
		int u=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]!=-1) {
				unq[u++]=arr[i];
			}
		}
		for (int i : unq) {
			System.out.print(i+" "); //replace -1 with Integer.Max_Value
		}
	}

}
