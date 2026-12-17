package array;

public class minimum_value {
	public static void main(String[] arg) {
		int arr[]= {10,50,60,40,20};
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		System.out.println("Minimum Value : "+min);
	}

}
