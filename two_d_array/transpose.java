package two_d_array;

public class transpose {

	public static void main(String[] args) {
		int A[][]= {{1,2},{3,4},{7,8}};
		int B[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				B[i][j]=A[j][i];
			}
		}
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(B[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
