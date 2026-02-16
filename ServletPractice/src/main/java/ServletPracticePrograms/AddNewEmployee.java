package ServletPracticePrograms;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.sql.*;

@WebServlet("/AddNewEmployee")
public class AddNewEmployee extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		int salary=Integer.parseInt(request.getParameter("salary"));
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/timepass","root","Vaibhav");
			if(conn!=null) {
				PreparedStatement stmt=conn.prepareStatement("insert into employee values('0',?,?,?)");
				stmt.setString(1, name);
				stmt.setString(2, email);
				stmt.setInt(3, salary);
				int value=stmt.executeUpdate();
				if(value>0) {
					RequestDispatcher r=request.getRequestDispatcher("AddEmployee.html");
					r.include(request, response);
					out.println("<h1>Employee added successfully</h1>");
				}
				else {
					out.println("<h1>Sorry...Employee not added</h1>");
				}
			}
			else {
				out.println("<h1>Database is not connected</h1>");
			}
		}
		catch(Exception ex) {
			out.println("<h1>Error is "+ex+"</h1>");
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
