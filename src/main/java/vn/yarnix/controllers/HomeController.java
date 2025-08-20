package vn.yarnix.controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class HomeController
 */
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public HomeController() {
    	super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Home</title></head>");
	    out.println("<body>");
	    
	    out.println("<form method=\"GET\" action=\"cookie\">");
	    out.println("    <input type=\"submit\" value=\"Cookie\" />");
	    out.println("</form><br>");
	    
	    out.println("<form method=\"GET\" action=\"session\">");
	    out.println("    <input type=\"submit\" value=\"Session\" />");
	    out.println("</form><br>");
	    
	    out.println("</body>");
	    out.println("</html>");
	}

}
