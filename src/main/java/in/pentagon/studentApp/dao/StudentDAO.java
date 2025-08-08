package in.pentagon.studentApp.dao;

import java.util.ArrayList;

import in.pentagon.studentApp.dto.Student;

public interface StudentDAO {
	//jdbc declarartion
	public boolean insertStudent(Student s);
	public boolean updatestudent(Student s);
	public boolean deleteStudent(int id);
	public Student getStudent(String mail,String password);
	public Student getStudent(long phone,String mail);
	public ArrayList<Student> getStudent(String mail);
	public ArrayList<Student> getStudent();
}
