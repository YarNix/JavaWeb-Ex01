package vn.yarnix.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class CookieController
 */
public class CookieController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CookieController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Cookie[] cookies = request.getCookies();
	    String username = null;
	    if (cookies != null) {
	        for (Cookie cookie : cookies) {
	            if ("username".equals(cookie.getName())) {
	                username = cookie.getValue();
	                break;
	            }
	        }
	    }
	    if (username == null) {
	        response.sendRedirect("login?returnTo=cookie");
	        return;
	    }
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head><title>Cookie</title></head>");
	    out.println("<body>");
	    out.println("<h1>Xin chào, " + username + "!</h1>");
	    
	    out.println("<form method=\"POST\" action=\"logout\">");
	    out.println("    <input type=\"submit\" value=\"Đăng xuất\" />");
	    out.println("</form><br>");

	    out.println("<h1>Thêm cookie</h1>");
	    out.println("<form method=\"POST\">");
	    out.println("    Tên: <input type=\"text\" name=\"key\">  ");
	    out.println("    Giá trị: <input type=\"text\" name=\"value\"> <br />");
	    out.println("    <input type=\"submit\" value=\"Submit\" />");
	    out.println("</form>");
	    
	    out.println("<h1> Các giá trị đã lưu:</h1>");
	    for (Cookie cookie : cookies) {
	    	if ("username".equals(cookie.getName())) continue;
	    	out.print("Tên : " + cookie.getName() + ", ");
	    	out.print("Giá trị: " + cookie.getValue() + " <br/>");
        }
	    
	    out.println("</body>");
	    out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String key = request.getParameter("key");
		String value = request.getParameter("value");
		if (key.isBlank() || value.isBlank())
		{
			doGet(request, response);
			return;
		}
		Cookie cookie = new Cookie(key, value);
		cookie.setMaxAge(60 * 60 * 24);
		response.addCookie(cookie);
		response.sendRedirect("");
	}

}
