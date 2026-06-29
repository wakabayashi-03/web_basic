package ch03;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SeasonServlet")
public class SeasonServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException {
 		//自作クラスのオブジェクト化
 		Season objSea = new Season();
 		//季節名の取得
 		String seasonName = objSea.getSeason();
 
 		//画面の出力
 		PrintWriter out = response.getWriter();
 		out.println("Season is " + seasonName);
 	}
 }