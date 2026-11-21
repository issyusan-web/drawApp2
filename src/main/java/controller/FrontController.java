package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.LoginAction;
import action.LogoutAction;
import action.RegisterAction;
import action.RegisterConfirmAction;

@WebServlet("/draw/*")
public class FrontController extends HttpServlet {

	//パスに対応してるインスタンスを生成し、格納するMap
	private Map<String, Action> actions = new HashMap<>();

	//Servletが生成されたときに１回だけ実行されるメソッド
	//機能が増えるごとに、Mapにパスとインスタンスを格納していく
	@Override
	public void init() {
		actions.put("/login", new LoginAction());
		actions.put("/logout", new LogoutAction());
		actions.put("/register", new RegisterAction());
		actions.put("/registerConfirm", new RegisterConfirmAction());
	}

	//画面遷移用メソッド
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//*の値を取得
		String pathInfo = request.getPathInfo();
		//何も無ければ404を表示
		if (pathInfo == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//ログインチェック
		//ログインしていない場合、
		//pathInfoの値が、about、login、registerでないなら、aboutにリダイレクトする
		//その3つのページはログインしていなくてもアクセスできるということ
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("user") == null) {
			if (!"/about".equals(pathInfo)
					&& !"/login".equals(pathInfo)
					&& !"/register".equals(pathInfo)) {
				response.sendRedirect(request.getContextPath() + "/draw/about");
				return;
			}
		}

		//遷移先のパスが入る変数
		String nextPath = "";

		//pathInfoの中身を判定後、遷移先のパスを格納
		switch (pathInfo) {

		//about.jspを表示
		case "/about":
			nextPath = "/about";
			break;
		//myPage.jspを表示
		case "/myPage":
			nextPath = "/myPage";
			break;
		//login.jspを表示
		case "/login":
			nextPath = "/login";
			break;
		//register.jspを表示
		case "/register":
			nextPath = "/user/register";
			break;

		//どれにも当てはまらなければ404を表示
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//nextPathを使ってJSPに遷移する
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp" + nextPath + ".jsp");
		rd.forward(request, response);

	}

	//POSTリクエストを受け取り、対応するActionを実行するメソッド
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//*の値を取得
		String pathInfo = request.getPathInfo();
		//何も無ければ404を表示
		if (pathInfo == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//ログインチェック
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("user") == null) {
			if (!"/login".equals(pathInfo)
					&& !"/register".equals(pathInfo)
					&& !"/registerConfirm".equals(pathInfo)) {
				response.sendRedirect(request.getContextPath() + "/draw/about");
				return;
			}
		}

		//遷移先のパスが入る変数
		String nextPath = "";

		//取得したパスに対応したインスタンスを格納する
		Action action = actions.get(pathInfo);
		//取得したパスが無ければ、nullが返ってくるので、その場合は404を表示
		if (action == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//処理メソッドを実行し、遷移先のパスとなる文字列を取得
		nextPath = action.execute(request, response);
		//もしnextPathの中身がnullなら、処理を終了
		if (nextPath == null) {
			return;
		}
		//nextPathを使ってJSPに遷移する
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp" + nextPath + ".jsp");
		rd.forward(request, response);

	}

}
