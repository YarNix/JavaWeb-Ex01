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
import java.util.Enumeration;

/**
 * Servlet implementation class SessionController
 */
public class SessionController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SessionController() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Object uname = session.getAttribute("username");
		if (uname instanceof String username) {
			response.setContentType("text/html;charset=UTF-8");
			PrintWriter out = response.getWriter();
			out.println("<!DOCTYPE html>");
		    out.println("<html>");
		    out.println("<head><title>Session</title></head>");
		    out.println("<body>");
		    out.println("<h1>Xin chào, " + username + "!</h1>");
		    
		    out.println("<form method=\"POST\" action=\"logout\">");
		    out.println("    <input type=\"submit\" value=\"Đăng xuất\" />");
		    out.println("</form><br>");

		    out.println("<h1>Thêm:</h1>");
		    out.println("<form method=\"POST\">");
		    out.println("    Tên: <input type=\"text\" name=\"key\">  ");
		    out.println("    Giá trị: <input type=\"text\" name=\"value\"> <br />");
		    out.println("    <input type=\"submit\" value=\"Submit\" />");
		    out.println("</form>");
		    
		    out.println("<h1> Các giá trị đã lưu:</h1>");
		    
		    for (Enumeration<String> e = session.getAttributeNames(); e.hasMoreElements();)
		    {
		    	String key = e.nextElement();
		    	if ("username".equals(key)) continue;
		    	out.print("Tên : " + key + ", ");
		    	out.print("Giá trị: " + session.getAttribute(key) + " <br/>");
		    }
		    
		    out.println("</body>");
		    out.println("</html>");
			
		}
		else
		{
			response.sendRedirect("login?returnTo=session");	
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String key = request.getParameter("key");
		String value = request.getParameter("value");
		if (key.isBlank() || value.isBlank())
		{
			doGet(request, response);
			return;
		}
		session.setAttribute(key, value);
		response.sendRedirect("");
	}

}
