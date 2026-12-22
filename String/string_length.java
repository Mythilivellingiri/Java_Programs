package String;

public class string_length {

	public static void main(String[] args) {
		String name="Mythili";
		//System.out.println(name.length()); 
		//System.out.println(name.charAt(0));
		//System.out.println(name.substring(3));
		//System.out.println(name.substring(0,3));
		//System.out.println(name.indexOf("i"));
		
		/*for(int i=0;i<name.length();i++) {
			System.out.println(name.charAt(i));
		}*/
		
		/*string s="java,python,c";
		  Strind arr[]=s.split(",");
		  for(int i=0;i<arr.length;i++){
		  	System.out.println(arr[i]);
		 */
		String str1=new String("Java");
		String str2=new String("Java");
		System.out.println(str1=str2);//is false because the reference is different
		System.out.print(str1.equals(str2));
	}

}
