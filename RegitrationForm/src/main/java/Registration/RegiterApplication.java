package Registration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegiterApplication")
public class RegiterApplication extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String contact=request.getParameter("contact");
		
		try {
//			com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
//			DriverManager.registerDriver(d);
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/Register","root","Vaibhav");
			if(conn!=null) {
				PreparedStatement stmt=conn.prepareStatement("insert into Employee values('0',?,?,?)");
				stmt.setString(1, name);
				stmt.setString(2, email);
				stmt.setString(3, contact);
				int value=stmt.executeUpdate();
				out.println((value>0)?"<h1>Register Successfully...</h1>":"<h1>Sorry Your Registration Failed...");
			}
			else {
				out.println("<h1>Database is not connected</h1>");
			}
		}
		catch(Exception ex) {
			System.out.println("Error is "+ex);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
