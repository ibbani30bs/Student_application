package in.pentagon.studentApp.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import in.pentagon.studentApp.dao.StudentDAO;
import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/Login")
public class Login extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		StudentDAO sdao=new StudentDAOImplementation();
		//CREATION OF new SESSION OBJECT 
		HttpSession session=req.getSession(true);
		//PrintWriter out=resp.getWriter();
		Student s=sdao.getStudent(req.getParameter("mail"),req.getParameter("password"));
		if(s!=null) {
			//out.println("<h1>Login successfull </h>");
			session.setAttribute("Student", s);
			req.setAttribute("success","Login successfull");
		    RequestDispatcher rd=req.getRequestDispatcher("Dashboard.jsp");
		    rd.forward(req, resp);	
		}
		else {
			//out.println("<h1>Failed to login</h>");
			req.setAttribute("Error","Failed to login");
		    RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
		    rd.forward(req, resp);
			
		}
	}
}
