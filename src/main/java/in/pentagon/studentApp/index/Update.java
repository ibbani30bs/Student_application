package in.pentagon.studentApp.index;

import java.util.Scanner;

import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;

public class Update {
		public static void update(Student s) {
		    Scanner sc=new Scanner(System.in);
		    StudentDAOImplementation sdao=new StudentDAOImplementation();
		    int choice=0;
		    
		    do {
		      System.out.println("<----------Update Student-------->");
		      System.out.println("1.Update Name");
		      System.out.println("2.Update Phone");
		      System.out.println("3.Update Mail");
		      System.out.println("4.Update Branch");
		      System.out.println("5.Update Loc");
		      System.out.println("6.Back to Dashboard");
		      
		      System.out.println("Enter Your Choice");
		      choice=sc.nextInt();
		      
		      switch(choice) {
		      
		      case 1:System.out.println("Enter the new Name to update");
		        s.setName(sc.next());
		        break;
		      
		      case 2:System.out.println("Enter the new Phone Number to Update");
		        s.setPhone(sc.nextLong());
		        break;
		      case 3:System.out.println("Enter the new Mail to Update");
		        s.setMail(sc.next());
		        break;
		      case 4:System.out.println("Enter the new  updated Branch");
		        s.setBranch(sc.next());
		        break;
		      case 5:System.out.println("Enter the new Location to Update");
		        s.setLoc(sc.next());
		        break;
		      case 6:System.out.println("Dashboard is Loading!!");
		        break;
		      default:System.out.println("Invalid Choice");
		      
		      }
		    
		      boolean a=sdao.updatestudent(s);
		      if(a) {
		        System.out.println("Data Updated Succesfully!!!!");
		      }
		      else {
		        System.out.println("Failed to Update.....!");
		      }
		    }while(choice!=6);
		      
		}
}
