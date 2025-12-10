package Employee;

public class Part_time_Employee extends Employee {
private int bonus;
private int leavedays;
public Part_time_Employee(String name, long id, String designation, String experience, String address,
		long sal_per_day, int bonus, int leavedays) {
	super(name, id, designation, experience, address, sal_per_day);
	this.bonus = bonus;
	this.leavedays = leavedays;
}

public int getBonus() {
	return bonus;
}

public void setBonus(int bonus) {
	this.bonus = bonus;
}

public int getLeavedays() {
	return leavedays;
}

public void setLeavedays(int leavedays) {
	this.leavedays = leavedays;
}

@Override
public String toString() {
	return "Part_time_Employee [bonus=" + bonus + ", leavedays=" + leavedays + "]";
}

@Override
void salarycalculation() {
	// TODO Auto-generated method stub
	
}

@Override
void project_allocation() {
	// TODO Auto-generated method stub
	
}

}
