package lambda;

public class Employee {
	int empid;
	String empName;
	String empCity;
	String empDepartment;
	public Employee(int empid, String empName, String empCity, String empDepartment) {
		super();
		this.empid = empid;
		this.empName = empName;
		this.empCity = empCity;
		this.empDepartment = empDepartment;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpCity() {
		return empCity;
	}
	public void setEmpCity(String empCity) {
		this.empCity = empCity;
	}
	public String getEmpDepartment() {
		return empDepartment;
	}
	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empName=" + empName + ", empCity=" + empCity + ", empDepartment="
				+ empDepartment + "]";
	}

}
