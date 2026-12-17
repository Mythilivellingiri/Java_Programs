package array;

public class sec_max_value {
	public static void main(String[] arg) {
		int arr[]= {10,50,60,40,20};
		int max=0;
		int sec=0;
		int tri=0;
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				tri=sec;
				sec=max;
				max=arr[i];
			}else if(arr[i]>tri) {
				tri=arr[i];
			}
		}
		System.out.println("Second maxmium Value : "+sec);
		System.out.println("Third maxmium Value : "+tri);
	}

}
