package String;

public class String_buffer {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Java");//it helps to modify already changed object
		sb.append("Programming");
		sb.insert(4, "Language");
		System.out.println(sb);
	}

}
