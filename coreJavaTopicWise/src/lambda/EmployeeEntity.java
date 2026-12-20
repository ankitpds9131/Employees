package lambda;

public class EmployeeEntity {
	
	int empid;
	@Override
	public String toString() {
		return "EmployeeEntity [empid=" + empid + ", empName=" + empName + ", empCity=" + empCity + ", empDepartment="
				+ empDepartment + "]";
	}
	String empName;
	String empCity;
	String empDepartment;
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

}
