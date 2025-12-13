package Employee;
import java.util.*;
public class Employee_Management {
void add(List<Employee> list, Scanner s)
{
	System.out.println("Enter 1 for Full-time")
	System.out.println("Enter 2 for Part-time");;
	System.out.println("Enter 3 for Exit");
	System.out.println("Ramkumar changed");
	
	System.out.println("Enter the choice");
	int n=s.nextInt();
	switch(n)
	{
	case 1:
		System.out.println("Enter the name");
		String name=s.next();
		System.out.println("Enter the id");
		long id=s.nextLong();
		System.out.println("Enter the designation");
		String desgn=s.next();
		System.out.println("Enter the address");
		String address=s.next();
		System.out.println("Enter the experience");
		String exp=s.next();
		System.out.println("Enter salary per day");
		long sal=s.nextLong();
		Full_Time_Employee obj1=new Full_Time_Employee(name, id, desgn, address, exp, sal, 5000, 5);
		System.out.println("Added succesfully");
		break;
	case 2:
		System.out.println("Enter the name");
		String name1=s.next();
		System.out.println("Enter the id");
		long id1=s.nextLong();
		System.out.println("Enter the designation");
		String desgn1=s.next();
		System.out.println("Enter the address");
		String address1=s.next();
		System.out.println("Enter the experience");
		String exp1=s.next();
		System.out.println("Enter salary per day");
		long sal1=s.nextLong();
		Part_time_Employee obj2=new Part_time_Employee(name1, id1, desgn1, address1, exp1, sal1, 2000, 3);		
		
	
}
	

}
}
