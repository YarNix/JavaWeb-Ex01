package vn.yarnix.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class LoginController
 */
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginController() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String returnUrl = request.getParameter("returnTo");
		response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Login</title></head>");
	    out.println("<body>");
	    out.println("<form method=\"POST\">");
	    out.println("    Username: <input type=\"text\" name=\"username\"> <br />");
	    out.println("    <input type=\"hidden\" name=\"returnUrl\" value=\"" + returnUrl + "\"/>");
	    out.println("    <input type=\"submit\" value=\"Submit\" />");
	    out.println("</form>");
	    out.println("</body>");
	    out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String returnUrl = request.getParameter("returnUrl");
		if (username.isBlank())
		{
			doGet(request, response);
			return;
		}

		Cookie usernameCookie = new Cookie("username", username);
		usernameCookie.setMaxAge(60 * 60 * 24);
		response.addCookie(usernameCookie);
		
		HttpSession s = request.getSession();
		s.setAttribute("username", username);
		s.setMaxInactiveInterval(30);
		
		if (returnUrl.compareTo("cookie") == 0)
			response.sendRedirect(request.getContextPath() + "/cookie");
		else if (returnUrl.compareTo("session") == 0)
			response.sendRedirect(request.getContextPath() + "/session");
		else
			response.sendRedirect("hello");
	}

}
