package ServletPractice;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/Validation")
public class Validation extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String username=request.getParameter("username");
		String password=request.getParameter("password");
		
		if(username.equals("vaibhu@9")&&password.equals("vaibhu@9")) {
//			out.println("<h1>Welcome Vaibhav</h1>");
			RequestDispatcher r=request.getRequestDispatcher("WelcomePage");
			r.forward(request, response);
		}
		else {
//			out.println("<h1>Sorry username or password is incorrect</h1>");
			RequestDispatcher r=request.getRequestDispatcher("Validation.html");
			r.include(request, response);
			out.println("<center><h1>username or password is incorrect</h1></center>");
		}
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
