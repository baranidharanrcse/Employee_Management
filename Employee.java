package Employee;
abstract public class Employee {
private String name;
private long id;
private String Designation;
private String Experience;
private String Address;
private long sal_per_day;
abstract void salarycalculation() ;
abstract void project_allocation();
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getDesignation() {
	return Designation;
}
public void setDesignation(String designation) {
	Designation = designation;
}
public String getExperience() {
	return Experience;
}
public void setExperience(String experience) {
	Experience = experience;
}
public String getAddress() {
	return Address;
}
public void setAddress(String address) {
	Address = address;
}
public long getSal_per_day() {
	return sal_per_day;
}
public void setSal_per_day(long sal_per_day) {
	this.sal_per_day = sal_per_day;
}
public Employee(String name, long id, String designation, String experience, String address,
		long sal_per_day) {
	super();
	this.name = name;
	this.id = id;
	Designation = designation;
	Experience = experience;
	Address = address;
	this.sal_per_day = sal_per_day;
}
@Override
public String toString() {
	return "Employee [name=" + name + ", id=" + id + ", Designation=" + Designation + ", Experience=" + Experience
			+ ", Address=" + Address + ", sal_per_day=" + sal_per_day + "]";
}

}
