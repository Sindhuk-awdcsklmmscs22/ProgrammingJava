package NumberPrograms;

public class PrimeNumberLogic1 {

	public static void main(String[] args) {
		
		int n = 20;
		for(int k =1 ; k<=n ; k++) {
			int count =0;
			for(int i=1; i<=k ; i++) {
				if(k%i==0) {
					count++;
				}
			}
			if(count==2) {
				System.out.println(k+" ========> PRIME");
			}
		}
	}
}
