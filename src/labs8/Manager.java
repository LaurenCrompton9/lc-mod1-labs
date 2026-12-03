package labs8;

import java.util.ArrayList;

public class Manager extends Employee {
	
	ArrayList<Employee> employees;
	
	Manager(int id, String jobTitle, String name) {
		super(id, jobTitle, name);
		// TODO Auto-generated constructor stub
	}
	
	void addEmployee(Employee emp){
		employees.add(emp);
	}

	String getInfo(){
		String info = super.getInfo();
		for(int i = 0; employees.size() < i; i++) {
			info += employees.get(i).getInfo();
		}
		return info;
	}
}
