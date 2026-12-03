package labs8;

public class Employee {
	int id;
	int idCount;
	String jobTitle;
	String name;
	
	Employee(int id, String jobTitle, String name){
		this.id = id;
		this.jobTitle = jobTitle;
		this.name = name;
	}
	
	int generatedID() {
			return idCount++;
		}
	
	String getInfo() {
		return "ID: " + id + " Name: " + name + " Job Title: " + jobTitle;
		}
	
	String getName() {
		return name;
	}
	
	void setId(int id) {
		this.id = id;
	}
	void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	void setName(String name) {
		this.name = name:
	}
	}
