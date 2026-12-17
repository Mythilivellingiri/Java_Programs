package array;

public class max_num {
	public static void main(String[] arg) {
		int arr[]= {10,50,60,40,20};
		int max=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		System.out.println("Maxmium Value : "+max);
	}

}
