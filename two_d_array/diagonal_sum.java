package two_d_array;

public class diagonal_sum {

	public static void main(String[] args) {
		int A[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(i==j) {
					sum=sum+A[i][j];
				}
			}
		}
		System.out.println(sum);

	}

}
