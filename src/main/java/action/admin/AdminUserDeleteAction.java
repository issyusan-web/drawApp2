package action.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import domain.User;
import service.UserService;

//管理者用ユーザー削除確認画面への遷移を行うActionクラス
public class AdminUserDeleteAction implements Action {

	//管理者権限と削除対象のユーザー情報を確認し、削除確認画面へ遷移するメソッド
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

		//削除対象のユーザーIDを取得
		String userIdStr = request.getParameter("userId");
		int userId = 0;
		//ユーザーIDの数値変換
		try {
			userId = Integer.parseInt(userIdStr);
		} catch (NumberFormatException e) {
			//整数型に変換できない場合はユーザー一覧画面へ戻す
			request.setAttribute("errorMsg", "指定されたユーザーは利用できません。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		// DBから対象ユーザー情報を取得
		UserService userService = new UserService();
		User targetUser = userService.findById(userId);

		//対象ユーザーが存在しない場合
		if (targetUser == null) {
			request.setAttribute("errorMsg", "ユーザー情報が取得できませんでした。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		//管理者ユーザーの削除を禁止
		if (targetUser.getAuth() == 1) {
			request.setAttribute("errorMsg", "管理者ユーザーは削除できません。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		//削除対象のユーザー情報をリクエストスコープに格納
		request.setAttribute("targetUser", targetUser);
		return "/admin/adminUserDeleteConfirm";

	}
}
