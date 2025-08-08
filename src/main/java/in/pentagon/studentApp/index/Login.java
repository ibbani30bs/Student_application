package in.pentagon.studentApp.index;

import java.util.ArrayList;
import java.util.Scanner;

import in.pentagon.studentApp.dao.StudentDAO;
import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;

public class Login {
	public static void login() {
		Scanner sc=new Scanner(System.in);
		int choice=0;
		StudentDAO sdao=new StudentDAOImplementation();
		System.out.println("<<--Login Page-->");
		System.out.println("Enter the mail ID:");
		String mail=sc.next();
		System.out.println("Enter the password:");
		String pass=sc.next();
		Student a=sdao.getStudent(mail,pass);
		if(a!=null) {
			System.out.println("Login successfull!! welcome "+a.getName());
			do {
				System.out.println("1.View Data");
				System.out.println("2.Search Data");
				System.out.println("3.Update account");
				System.out.println("4.Reset password");
				System.out.println("5.Back to main menu");
				if(a.getId()==2) {// for admin
					System.out.println("6.view all users");
					System.out.println("Delete the user");
				}
				choice=sc.nextInt();
				switch(choice) {
				case 1:System.out.println(a);
				break;
				case 2:System.out.println("Enter the Student Name");
					  String name=sc.next();
					  ArrayList<Student> sl=sdao.getStudent(name);
					  for(Student s:sl) {
					 System.out.println("Student id: "+s.getId());
						System.out.println("Student name: "+s.getName());
						System.out.println("Student branch: "+s.getBranch());
						System.out.println("Student location: "+s.getLoc());
						System.out.println("Student phone: "+s.getPhone());
				}
				break;//search user logic-assignment				break;
				case 3:Update.update(a);
				break;
				case 4:Password.reset(a);
				break;	
				case 5:System.out.println("going back to menu...");
				break;
				case 6:ArrayList<Student> sl1=sdao.getStudent();
					  for(Student s:sl1) {
					  System.out.println(sl1);
				}//view all user logic
				break;
				case 7:System.out.println("Enter the Student id to delete: ");
				int id = sc.nextInt();
				boolean res = sdao.deleteStudent(id);
				if(res) {
					System.out.println("Student deleted successfully!");
					}
					else {
						System.out.println("Student not found or could not be deleted!");
					}
					break;
				default:System.out.println("Invalid choice!!!!!!!!try again");
				}
			}
				while(choice!=5);
				
		}
		else {
			System.out.println("Failed to login");
		}
	}

}
