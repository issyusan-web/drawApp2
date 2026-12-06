package action.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import domain.User;
import service.UserService;

//ユーザー一覧を取得し、リクエストスコープに保存するクラス
public class UserListAction implements Action {
	//管理者権限を確認し、全ユーザーの情報を取得してリクエストスコープに保存するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//管理者権限のチェック
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");

		if (user.getAuth() != 1) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return null;
		}

		//全ユーザー取得
		UserService userService = new UserService();
		List<User> userList = userService.getAllUsers();

		//ユーザー一覧をリクエストスコープに格納
		request.setAttribute("userList", userList);
		return null;
	}

}
