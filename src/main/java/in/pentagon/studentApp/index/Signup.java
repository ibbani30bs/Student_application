package in.pentagon.studentApp.index;

import java.util.Scanner;

import in.pentagon.studentApp.dao.StudentDAO;
import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.RequestDispatcher;

public class Signup {
	public static void signup() {
		Scanner sc=new Scanner(System.in);
		//engine e=new Petrol();
		//payment p=new credit();
		StudentDAO sdao=new StudentDAOImplementation();// creating implementation class reference object
		//creation of pojo class object
		Student s=new Student();
		System.out.println("<--Student Signup-->");
		System.out.println("Enter the name");
		//string name=sc.next();
		//s.setName(name);
		s.setName(sc.next());
		System.out.println("Enter the phone");
		s.setPhone(sc.nextLong());
		System.out.println("Enter the mail id");
		s.setMail(sc.next());
		System.out.println("Enter the branch");
		s.setBranch(sc.next());
		System.out.println("Enter the location");
		s.setLoc(sc.next());
		System.out.println("Enter the new password");
		String password=sc.next();
		System.out.println("Confirm password");

		String confirmPassword=sc.next();
		//validating password and confirm password
		if(password.equals(confirmPassword)){
			s.setPassword(confirmPassword);
			boolean res=sdao.insertStudent(s);
			if(res) {
				System.out.println("Data added successfully");
//				req.setAttribute("success","Data added successfully");
//				RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
//				rd.forward(req, res);
			}
			else {
				System.out.println("Failed to create a account!!");
//				req.setAttribute("error","Failed to signup");
//				RequestDispatcher rd=req.getRequestDispatcher("signup.jsp");
//				rd.forward(req, res);
			}
		}
		else {
			System.out.println("Password mismatch");
			}
}
	}
