package ch13;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SelectServlet2")
public class SelectServlet2 extends HttpServlet{

 	public void doGet(HttpServletRequest request ,HttpServletResponse response)
 			throws ServletException ,IOException{
 
 		String error = "";
 
 		try{
 			//パラメータの取得
 			String id = request.getParameter("id");
 
 			//配列宣言
 			ArrayList<AccountInfo> list = new ArrayList<AccountInfo>();
 
 			//オブジェクト宣言
 			AccountDao2 objDao2 = new AccountDao2();
 
 			//全検索メソッドを呼び出し
 			list = objDao2.search(id);
 
 			//検索結果を持ってlist2.jspにフォワード
 			request.setAttribute("list", list);
 
 		}catch (IllegalStateException e) {
 			error ="DB接続エラーの為、一覧表示はできませんでした。";
 
 		}catch(Exception e){
 			error ="予期せぬエラーが発生しました。<br>"+e;
 
 		}finally{
 			request.setAttribute("error", error);
 			request.getRequestDispatcher("/view/ch13/list2.jsp").forward(request, response);
 		}
 	}
 }