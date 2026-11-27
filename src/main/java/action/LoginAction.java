package action;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.User;
import service.UserService;

//ログインリクエストを処理するクラス
public class LoginAction implements Action {
	//ユーザーの入力した情報をチェックして、登録されてるユーザーか確認する。
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		// ユーザーが入力した情報を取得 
		String loginId = request.getParameter("loginId");
		String password = request.getParameter("password");
		//ID、パスワードの入力チェック
		//入力内容が間違っていた場合
		if (loginId == null || loginId.isEmpty() ||
				password == null || password.isEmpty()) {
			//リクエストスコープにエラーメッセージを格納
			request.setAttribute("loginError", "ログインIDとパスワードを入力してください。");
			//ログインページに戻して、再入力を促す
			return "/login";
		}

		// UserLoginService の loginCheck メソッドに取得した情報を渡す 
		UserService userService = new UserService();
		User user = userService.authenticate(loginId, password);

		// ログインに成功した場合
		if (user != null) {
			//セッションスコープに user を保存。
			HttpSession session = request.getSession();
			session.setAttribute("user", user);
			//管理ページへリダイレクト
			response.sendRedirect(request.getContextPath() + "/draw/admin");
			return null;

			//ログインIDやパスワードが間違っていた場合
		} else {
			//リクエストスコープにエラーメッセージを格納
			request.setAttribute("loginError", "ログインID またはパスワードが間違っています。");
			//loginページに戻して、再入力を促す
			return "/login";
		}
	}
}
