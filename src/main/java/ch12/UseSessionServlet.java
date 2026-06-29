package ch12;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UseSessionServlet")
public class UseSessionServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//セッションオブジェクトの生成
		HttpSession session = request.getSession();
		//セッションへのデータの登録
		session.setAttribute("bookTitle", "JSPサーブレットの本");
		request.getRequestDispatcher("/view/ch12/useSession.jsp").forward(request, response);
	}
}