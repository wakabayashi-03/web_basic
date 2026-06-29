package ch05;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/OutputHtmlServlet")
public class OutputHtmlServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException {
 		//HTMLの出力
 		PrintWriter out = response.getWriter();
 		out.println("<HTML>");
 		out.println("<HEAD>");
 		out.println("<TITLE>HTMLを出力するサーブレット</TITLE>");
 		out.println("</HEAD>");
 		out.println("<BODY>");
 		out.println("HTMLを出力するサーブレット");
 		out.println("</BODY>");
 		out.println("</HTML>");
 	}
 }