package ch08;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdditionReceiptServlet1")
public class AdditionReceiptServlet1 extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//入力データの取得
		String strNum1 = request.getParameter("num1");
		String strNum2 = request.getParameter("num2");

		//計算処理の実行
		int num1 = Integer.parseInt(strNum1);
		int num2 = Integer.parseInt(strNum2);
		int answer = num1 + num2;

		//文字コードの設定と画面表示
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println(num1 + "+" + num2 + "の答えは" + answer + "です。");
	}
}