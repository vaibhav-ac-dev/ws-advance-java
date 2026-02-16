package ServletPractice;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginForm")
public class LoginForm extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String email=request.getParameter("username");
		String contact=request.getParameter("password");
		
		try {
//			com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
//			DriverManager.registerDriver(d);
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/register", "root", "Vaibhav");
			
			if(conn!=null) {
				PreparedStatement stmt=conn.prepareStatement("select *from User where email=? and contact=?");
				stmt.setString(1, email);
				stmt.setString(2, contact);
				ResultSet rs=stmt.executeQuery();
				if((rs.next())) {
//					out.println("<h1>User is already present</h1>");
					RequestDispatcher r=request.getRequestDispatcher("WelcomePage");
					r.forward(request, response);
				}
				else {
					RequestDispatcher r=request.getRequestDispatcher("LoginForm.html");
					r.include(request, response);
					out.println("<center><h1>username or password is incorrect</h1></center>");
					
//					stmt=conn.prepareStatement("insert into User values('0',?,?)");
//					stmt.setString(1, email);
//					stmt.setString(2, contact);
//					int value=stmt.executeUpdate();
//					if(value>0) {
//						out.println("<h1>Registration Successful</h1>");
//					}
//					else {
//						out.println("<h1>Registration Failed</h1>");
//					}
				}
			}
			else {
				out.println("Database is not connected");
			}
		}
		catch(Exception ex) {
			out.println("Error is "+ex);
		}
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
