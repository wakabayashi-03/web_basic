package ch08;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PostReceiptServlet")
public class PostReceiptServlet extends HttpServlet {

 	public void doPost(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException { 
 		//パラメータの取得
 		String name = request.getParameter("onamae");
 
 		//画面出力
 		PrintWriter out = response.getWriter();
 		out.println("お名前は" + name + "さんですね。");
 	}
 }