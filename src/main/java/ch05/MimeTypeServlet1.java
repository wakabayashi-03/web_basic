package ch05;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MimeTypeServlet1")
public class MimeTypeServlet1 extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException { 
 		//画面の出力
 		response.setContentType("text/plain; charset=UTF-8");
 		PrintWriter out = response.getWriter();
 		out.println("MIMEタイプによる");
 		out.println("出力の違いを");
 		out.println("確認しましょう");
 	}
 }