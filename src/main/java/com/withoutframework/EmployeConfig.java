package com.withoutframework;

public class EmployeConfig {
	private static Employee emp;

	public Employee Econfig() {
        if (emp == null) {
            emp = Employee.create(1, "afroz", "ASE", 9898);
        }
        return emp;
	
	}
	
}
