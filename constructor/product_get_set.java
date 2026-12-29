package constructor;
class Product{
	private int pid;
	private String pname;
	private String quality;
	
	public void setpid(int pid) {
		this.pid=pid;
	}
	public int getpid(){
		return pid;
	}
	
	public void setpname(String pname) {
		this.pname=pname;
	}
	public String getpname() {
		return pname;
	}
	
	public void setquality(String quality) {
		this.quality=quality;
	}
	public String getquality() {
		return quality;
	}
}

public class product_get_set {

	public static void main(String[] args) {
		Product p=new Product();
		p.setpid(101);
		p.setpname("mobile");
		p.setquality("medium");
		System.out.println("PRODUCT ID : "+p.getpid());
		System.out.println("Name : "+p.getpname());
		System.out.println("Salary :"+p.getquality());

	}

}
