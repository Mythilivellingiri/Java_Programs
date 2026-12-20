package two_d_array;

public class inverse_matrix {

	public static void main(String[] args) {
		int A[][]= {{1,2},{3,4}};
		float B[][]=new float[2][2];
		int ad=1;
		int bc=1;
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				if(i==j) {
					ad=ad*A[i][j];
					B[i][j]=A[1-i][1-j];
				}else {
					bc=bc*A[i][j];
					B[i][j]=-A[i][j];
				}
			}
		}
		int deteriment=ad-bc;
		if (deteriment==0) {
			System.out.println("The matrix has no inverse");
		}else {
			for(int i=0;i<2;i++) {
				for(int j=0;j<2;j++) {
					B[i][j]=B[i][j]/deteriment;
					System.out.print(B[i][j]+" ");
				}
				System.out.println();			
			}
		}

	}

}
