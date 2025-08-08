package in.pentagon.studentApp.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import in.pentagon.studentApp.dao.StudentDAO;
import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Forgot")
public class ForgotPassword extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		StudentDAO sdao=new StudentDAOImplementation();
		PrintWriter out=resp.getWriter();
		Student s=sdao.getStudent(Long.parseLong(req.getParameter("phone")),req.getParameter("mail"));
		if(s!=null) {
			if(req.getParameter("password").equals(req.getParameter("confirm"))) {
				s.setPassword(req.getParameter("password"));
				boolean res=sdao.updatestudent(s);
				if(res) {
					out.println("<h1>Password updated successfully</h>");
					
				}else {
					out.println("<h1>Failed to  updated password</h>");

				}
				}else {
					out.println("<h1>Password mismatch</h>");
				}
			}
			else {
				
				out.print("<h1>Invalid User details!</h1>");
			}
		}
	}