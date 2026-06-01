package Task;

public class PerfectNumberInARRAY {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {2,6,8,5,9,12};
		for (int i = 0; i < array.length; i++) {
			int number = array[i];
			int sum =0;
			for(int j=1; j<number; j++) {
				if (number%j==0) {
					sum+=j;
				}
			}
			if (sum==array[i]) {
				System.out.println(array[i]+" - perfect number");
			} else {
				System.out.println(array[i]+" - not perfect number");
			}
		}
	}

}
