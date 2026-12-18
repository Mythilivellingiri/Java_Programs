package array;

public class avg_array {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		int sum=0;
		int count=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			count=count+1;
		}
		int avg=sum/count;
		System.out.println(avg);

	}

}
