package in.pentagon.studentApp.servlets;

import java.io.IOException;
//import java.io.PrintWriter;

import in.pentagon.studentApp.dao.StudentDAO;
import in.pentagon.studentApp.dao.StudentDAOImplementation;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class signup extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//creating the object of POJO class
				Student s=new Student();
				//creating ref object of StudentDAO
				StudentDAO sdao=new StudentDAOImplementation();
				//creating PrintWriter class object
				//--PrintWriter out=resp.getWriter();
				//collecting the data from the UI
				//String name=req.getParameter("name");
				//s.setName(name);
				s.setName(req.getParameter("name"));
				//String s_p=req.getParameter("Phone");
				//long phone=Long.parseLong(s_p); ///pareLong is method present in Long (Long convert string to long by using wrapper class)
				//s.setphone(phone);
				s.setPhone(Long.parseLong(req.getParameter("phone")));
				s.setMail(req.getParameter("mail"));
				s.setBranch(req.getParameter("branch"));
				s.setLoc(req.getParameter("loc"));
			
				if(req.getParameter("password").equals(req.getParameter("confirm"))) {
					s.setPassword(req.getParameter("password"));
					boolean res=sdao.insertStudent(s);
					if(res) {
						//out.println("<h1>Data added successfully!</h1>");
						req.setAttribute("success","Data added successfully");
						RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
						rd.forward(req, resp);
					}
					else {
						//out.println("<h1>Failed to signup!</h1>");
						req.setAttribute("success","Data added successfully");
						RequestDispatcher rd=req.getRequestDispatcher("Signup.jsp");
						rd.forward(req, resp);
					}
				}
				else {
					//out.println("<h1>Password mismatch!</h1>");
					req.setAttribute("success","Data added successfully");
					RequestDispatcher rd=req.getRequestDispatcher("signup.jsp");
					rd.forward(req, resp);
				}
	}

}
