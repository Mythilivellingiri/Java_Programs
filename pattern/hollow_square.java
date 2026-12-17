package pattern;

public class hollow_square {

	public static void main(String[] args) {
		int rc=5;
		for(int i=1;i<=rc;i++) {
			for(int j=1;j<=rc;j++) {
				if((i==1)||(i==rc)||(j==1)||(j==rc)) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}

}
