package ch12;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UsefulRangeServlet")
public class UsefulRangeServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response)
 			throws ServletException, IOException {
 
 		//セッションオブジェクトの生成
 		HttpSession session = request.getSession();
 		//セッションからのデータの取得
 		Integer sessionCount = (Integer)session.getAttribute("SessionCount");
 		//セッションデータがない場合の初期化処理
 		if(sessionCount == null){
 			sessionCount = 0;
 		}
 		//カウント変数をインクリメントしセッションへの登録
 		session.setAttribute("SessionCount", ++sessionCount);
 
 		//リクエストからのデータの取得
 		Integer requestCount = (Integer)request.getAttribute("RequestCount");
 		//リクエストデータがない場合の初期化処理
 		if(requestCount == null){
 			requestCount = 0;
 		}
 		//カウント変数をインクリメントしリクエストへ登録
 		request.setAttribute("RequestCount", ++requestCount);
 
 		request.getRequestDispatcher("/view/ch12/usefulRange.jsp").forward(request, response);
 	}
 }