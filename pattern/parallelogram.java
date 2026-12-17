package pattern;

public class parallelogram {

	public static void main(String[] args) {
		int rows=5;
		for(int i=1;i<=rows;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=rows-1;k++) {
				System.out.print("*");
			}
			System.out.println();		
		}
		for(int i=rows;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=rows-1;k++) {
				System.out.print("*");
			}
			System.out.println();		
		}


	}

}