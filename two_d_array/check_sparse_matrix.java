package two_d_array;

public class check_sparse_matrix {

	public static void main(String[] args) {
		int A[][]= {{0,0,1},{0,0,0},{1,0,0}};
		int total=0;
		int zero=0;
		int non_zero=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(A[i][j]==0) {
					zero=zero+1;
				}
				else {
					non_zero=non_zero+1;
				}
				total=total+1;
			}
		}
		System.out.println("Number of total : "+total);
		System.out.println("Number of zeros : "+zero);
		System.out.println("Number of non_zeros : "+non_zero);
		if(zero>non_zero) {
			System.out.println("The given matrix is a sparse matrix");
		}else {
			System.out.println("The given matrix is a not a sparse matrix");
		}

	}

}
