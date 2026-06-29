package ch08;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdditionReceiptServlet2")
public class AdditionReceiptServlet2 extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException {
 
 		String strNum1 = request.getParameter("num1");	//入力パラメータの取得
 		String strNum2 = request.getParameter("num2");	//入力パラメータの取得
 		String message = null; 				//エラーメッセージ用変数
 		int answer = 0;						//計算結果用変数
 
 		//入力チェック
 		if(strNum1 == null || strNum2 == null){
 			//ダイレクトアクセス時のエラー設定
 			message = "フォーム画面から入力してね。";
 		}else if(strNum1.equals("") || strNum2.equals("")){
 			//空白の場合のエラー設定
 			message = "何も入力されていませんよ。";
 		}else{
 			try{
 				int num1 = Integer.parseInt(strNum1);
 				int num2 = Integer.parseInt(strNum2);
 				answer = num1 + num2;
 
 			}catch(NumberFormatException e){
 				//文字が入力された場合のエラー設定
 				message = "数字を入力してね。";
 			}
 		}
 
 		response.setContentType("text/html; charset=UTF-8");
 		PrintWriter out = response.getWriter();
 
 		if(message == null){
 			out.println(strNum1 + "+" + strNum2 + "の答えは" + answer + "です。");
 		}else{
 			out.println(message);
 		}
 	}
 }