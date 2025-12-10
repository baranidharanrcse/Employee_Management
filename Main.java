package Employee;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		ArrayList<Employee> list =new ArrayList<>();
		Scanner s=new Scanner(System.in);
		Employee_Management obj=new Employee_Management();
		boolean flag=true;
		do
		{
			System.out.println("Enter 1 for Adding Employee");
			System.out.println("Enter 2 for Update Employee");
			System.out.println("Enter 3 for Search Employee");
			System.out.println("Enter 4 for Delete Employee");
			System.out.println("Enter 5 for View Employee");
			System.out.println("Enter 6 for Exit");
			System.out.println("Enter the choice");
			int n=s.nextInt();
			switch(n)
			{
			case 1:
			obj.add(list,s);
			}
			
		}while(flag==true);
		
	}

}
