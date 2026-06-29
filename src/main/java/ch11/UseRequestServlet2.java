package ch11;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UseRequestServlet2")
public class UseRequestServlet2 extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//Userオブジェクトの生成
		User objUser = new User();
		objUser.setName("神田タロー");
		objUser.setAge(25);

		//リクエストスコープへのUserオブジェクトの登録
		request.setAttribute("RequestUser", objUser);
		request.getRequestDispatcher("/view/ch11/useRequest2.jsp").forward(request, response);
	}
}