package com.withoutframework;

public class Employee {
	private int eid;
	private String ename;
	private String role;
	private int phone;
	
	
	
	
	private Employee() {
		super();
	}

	

	
	private Employee(int eid, String ename, String role, int phone) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.role = role;
		this.phone = phone;
		System.out.println("  Emp controctur with all feilds ");

	}
private static Employee emp;

	static Employee create(int eid,String ename,String role,int phone ) {
		if(emp==null) {
		
		emp=new Employee(eid,ename,role,phone);
		}
		return emp;
	}

	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", role=" + role + ", phone=" + phone + "]";
	}
	

}
