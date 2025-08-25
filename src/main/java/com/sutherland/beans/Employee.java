package com.sutherland.beans;

public class Employee {	
		private int code ;
		private double salary ;
		private String empName;
		public Employee(int code,String empName,double salary) {
			super();
			this.code = code;
			this.salary = salary;
			this.empName = empName;
		}
		public int getCode() {
			return code;
		}
		public void setCode(int code) {
			this.code = code;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public String getEmpName() {
			return empName;
		}
		public void setEmpName(String empName) {
			this.empName = empName;
		}
		
		
		
		
}
