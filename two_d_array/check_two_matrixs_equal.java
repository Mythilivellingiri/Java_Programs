package two_d_array;

public class check_two_matrixs_equal {

	public static void main(String[] args) {
		boolean equal=true;
		int A[][]= {{1,2},{3,4}};
		int B[][]= {{1,5},{3,4}};
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				if(A[i][j]!=B[i][j]) {
					equal=false;
				}
			}
		}
		if(equal) {
			System.out.println("The given two matrixs are EQUAL");
		}else {
			System.out.println("The given two matrixs are NOT EQUAL");
		}
	}

}
