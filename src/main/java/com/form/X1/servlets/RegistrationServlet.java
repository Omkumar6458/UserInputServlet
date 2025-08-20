package com.form.X1.servlets;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
/**
 * Servlet implementation class RegistrationServlet
 */
@WebServlet("/reg")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegistrationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String sname = request.getParameter("sname");
		String [] quals = request.getParameterValues("squal");
		
		String squal ="";
		for(String qual : quals)
		{
			squal = squal + qual +"<br>";
		}
		
		String sgender = request.getParameter("sgender");
		
		
		String[] courses =request.getParameterValues("scourses");
		
		String scourses ="";
		
		for(String course : courses)
		{
			scourses = scourses + course + "<br>";
		}
		
		
		
		
		String location = request.getParameter("Location");
		String saddr = request.getParameter("saddr");
		
		
		out.println("<html>");
		out.println("<body>");
		out.println("<h1 style ='color : red;' align ='center'> Student data here </h1> ");
		
		out.println("<h2 style = 'color : blue;' align ='center'>  DATA  </h2>");
		out.println("<table border ='2' align ='center'> ");
		
		out.println("<tr> <td> Student Name </td> <td> "+sname+" </td> </tr>");
		out.println("<tr> <td> Student Qualification </td> <td> "+squal+" </td> </tr>");
		
		out.println("<tr> <td> Student Gender </td> <td> "+sgender+" </td> </tr>");
		
		out.println("<tr> <td> Student Courses </td> <td> "+scourses+" </td> </tr>");
		
		out.println("<tr> <td> Student location </td> <td> "+location+" </td> </tr>");
		
		out.println("<tr> <td> Student  Address </td> <td> "+saddr+" </td> </tr>");
		
		
		out.println("</table>");
		
		out.println("<h3 align ='center'> ");
		out.println("<a href='./registrationform.html'>|REGISTRATION FORM|</a>");

		out.println("<h3> </body> </html>");
		
		
	}

}
