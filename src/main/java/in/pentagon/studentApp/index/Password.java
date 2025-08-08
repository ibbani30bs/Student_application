package in.pentagon.studentApp.index;

import java.util.Scanner;

import in.pentagon.studentApp.dao.StudentDAO;
import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;

public class Password {
	public static void reset(Student s) {
		Scanner sc=new Scanner(System.in);
		StudentDAO sdao= new StudentDAOImplementation();
		System.out.println("Enter the phone number:");
		long phone =sc.nextLong();
		
		System.out.println("Enter the mail Id:");
		String mail =sc.next();
		
		if(s.getPhone()==phone && s.getMail().equals(mail)){// validation 
			System.out.println("Set the new password:");
			String pass= sc.next();
			 
			System.out.println("Confirm the password:");
			String confirm=sc.next();
			
			if(pass.equals(confirm)) {
				boolean res=sdao.updatestudent(s);
				if(res) {
					System.out.println("Password updated successfully");
				}else {
					System.out.println("Failed to update");
					
				}
			}
			else {
				System.out.println("Password mismatch");
			}
		}
			else {
				System.out.println("Incorrect phone or mail id");
				
			}
	}

}
		
	
		