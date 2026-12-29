package constructor;
class Employee{
	private int empid;
	private String name;
	private double salary;
	
	public void setid(int empid) {
		this.empid=empid;
	}
	public int getid(){
		return empid;
	}
	
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}
	
	public void setsalary(double salary) {
		this.salary=salary;
	}
	public double getsalary() {
		return salary;
	}
}

public class employee_details {

	public static void main(String[] args) {
		Employee e=new Employee();
		e.setid(101);
		e.setname("mani");
		e.setsalary(150000);
		System.out.println("ID : "+e.getid());
		System.out.println("Name : "+e.getname());
		System.out.println("Salary :"+e.getsalary());

	}

}
