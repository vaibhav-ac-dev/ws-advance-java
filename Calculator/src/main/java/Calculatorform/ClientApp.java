package Calculatorform;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ClientApp")
public class ClientApp extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		int a=Integer.parseInt(request.getParameter("First"));
		int b=Integer.parseInt(request.getParameter("Second"));
		String ops=request.getParameter("Ops");
		
		switch(ops) {
		case "+":out.println("<h1>Addition of "+a+" and "+b+" is = "+(a+b)+"</h1>");
			break;
			
		case "-":out.println("<h1>Subtraction of "+a+" and "+b+" is = "+(a-b)+"</h1>");
			break;
			
		case "*":out.println("<h1>Multiplication of "+a+" and "+b+" is = "+(a*b)+"</h1>");
			break;
			
		case "/":out.println("<h1>Division of "+a+" and "+b+" is = "+(a/b)+"</h1>");
			break;
			
		case "%":out.println("<h1>Reminder of "+a+" and "+b+" is = "+(a%b)+"</h1>");
			break;
			
		default: out.println("<h1>Wrong Choice</h1>");
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
