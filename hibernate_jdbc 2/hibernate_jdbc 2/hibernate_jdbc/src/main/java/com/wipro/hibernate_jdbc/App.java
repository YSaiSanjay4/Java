package com.wipro.hibernate_jdbc;
 
import java.util.List;
import java.util.Scanner;
 
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.hexaware.ems.entity.Employee;
import com.hexaware.ems.service.IEmployeeService;
 
/**
* Hello world!
*
*/
public class App {
	static Scanner scanner=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Hello World!");
 
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
 
		IEmployeeService service = context.getBean(IEmployeeService.class);
		boolean flag=true;
		while (flag) {
 
            System.out.println("*****Welcome to EMS*****");
            System.out.println("1.ADD EMPLOYEE");
            System.out.println("2.SHOW ALL EMPLOYEES");
            System.out.println("3.UPDATE EMPLOYEE");
            System.out.println("4.DELETE EMPLOYEE");
            System.out.println("5.SHOW EMPLOYEE BY EID");
            System.out.println("0.EXIT");
 
            int choice = scanner.nextInt();
 
            switch (choice) {
 
            case 1:
                Employee emp = readEmpData();
 
                service.addEmp(emp);
                System.out.println("Employee added successfully..");
                break;
 
            case 2:
                List<Employee> list = service.getAllEmployees();
                list.forEach(System.out::println);
                break;
 
            case 3:
                System.out.println("Enter Employee ID to update:");
                int uid = scanner.nextInt();
                Employee updatedEmp = readEmpData();
                updatedEmp.setEid(uid);
                service.updateEmployee(updatedEmp);
                System.out.println("Employee updated successfully");
                break;
 
            case 4:
                System.out.println("Enter Employee ID to delete:");
                int did = scanner.nextInt();
                service.deleteByEid(did);
                System.out.println("Employee deleted successfully");
                break;
 
            case 5:
                System.out.println("Enter Eid to Search Employee");
                int eid = scanner.nextInt();
 
                Employee employee = service.getByEid(eid);
                System.out.println(employee);
                break;
 
            case 0:
                flag = false;
                System.out.println("Logout successfully..");
                break;
 
            default:
                System.err.println("Invalid option");
            }
        }
    }
 
    public static Employee readEmpData() {
 
        Employee emp = new Employee();
 
        System.out.println("Enter Eid");
        emp.setEid(scanner.nextInt());
 
        System.out.println("Enter Ename");
        emp.setEname(scanner.next());
 
        System.out.println("Enter Salary");
        emp.setSalary(scanner.nextDouble());
 
        return emp;
    }}