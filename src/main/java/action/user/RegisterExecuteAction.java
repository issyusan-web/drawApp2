package action.user;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import action.Action;
import domain.User;
import service.UserService;

public class RegisterExecuteAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//ユーザーが入力した情報を取得
		String loginId = request.getParameter("loginId");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		// 登録する会員情報を Domain に格納 
		User user = new User(loginId, password, name);
		UserService userService  = new UserService();
		boolean result = userService.registerUser(user);

		// 登録に成功した場合は result に true が格納されている
		if (result) {
			return "/user/registerDone";
		} else {
			// 新規会員登録に失敗した場合はエラーメッセージを用意して会員登録画面へ戻す
			request.setAttribute("registerError", "新規会員登録に失敗しました。");
			return "/user/register";
		}
	}

}
