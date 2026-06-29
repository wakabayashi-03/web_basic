package ch09;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ChangeForwardServlet")
public class ChangeForwardServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException {
 
 		String strNum = request.getParameter("num");	//入力パラメータの取得
 		String message = null;	//エラーメッセージ用変数
 
 		//入力パラメータのエラーチェック
 		if(strNum == null){
 			message = "フォーム画面から入力してね。";
 		}else if(strNum.equals("")){
 			message = "何も入力されていませんよ。";
 		}else{
 			try{
 				Integer.parseInt(strNum);
 
 			}catch(NumberFormatException e){
 				message = "数字を入力してね。";
 			}
 		}
 
 		//条件分岐による遷移先の変更処理
 		if(message == null){
 			RequestDispatcher dispatcher =
 				request.getRequestDispatcher("/view/ch09/changeForward2.jsp?strNum="+strNum);
 			dispatcher.forward(request, response);
 		}else{
 			RequestDispatcher dispatcher =
 				request.getRequestDispatcher("/view/ch09/changeForward3.jsp?message="+message);
 			dispatcher.forward(request, response);
 		}
	
 	}
 }