package entities;


public class Emp {
	int empid;
	String name;
	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emp(int empid, String name) {
		super();
		this.empid = empid;
		this.name = name;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

    //this acts as business logic
	public String toString() {
		//extra task - logging
		return "Emp [empid=" + empid + ", name=" + name + "]";
		//extra task
	}
	
	

}
