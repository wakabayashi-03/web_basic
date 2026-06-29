package ch12;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UseSessionFormServlet2")
public class UseSessionFormServlet2 extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//セッションオブジェクトの取得
		HttpSession session = request.getSession();
		//セッションがある場合、セッションを破棄
		if(session != null){
			session.invalidate();
		}

		request.getRequestDispatcher("/view/ch12/useSessionForm1.jsp").forward(request, response);
	}
}