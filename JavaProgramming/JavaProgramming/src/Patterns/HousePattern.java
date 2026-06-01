package Patterns;

public class HousePattern {

	public static void main(String[] args) {
		int n = 12;
		for (int i = 0; i <5; i++) {
			for (int j = 1; j < 5 - i; j++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= (2 * i + 1); j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for (int i = 6; i <= n; i++) {
			for (int j = 1; j <= 9; j++) {
				if ((i == 6 || i==7 || i== 8) && (j == 3 || j == 4 || j == 6 || j == 7)
						|| i==9 || i==10 || (i==11 && (j==2 || j==3 || j==4 || j==6 || j==7 || j==8) 
						|| (i==12 && (j==3 || j==7)))) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}
