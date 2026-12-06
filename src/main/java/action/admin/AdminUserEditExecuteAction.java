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
import validation.Validation;

//管理者によるユーザー情報の更新を実行するクラス
public class AdminUserEditExecuteAction implements Action {
	//管理者権限と編集対象のユーザー情報を確認し、入力内容を検証して更新処理を実行するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//管理者権限のチェック
		HttpSession session = request.getSession(false);
		User loginUser = (User) session.getAttribute("user");

		if (loginUser.getAuth() != 1) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return null;
		}

		//リクエストパラメータを取得
		String userEditLoginId = request.getParameter("userEditLoginId");
		String userEditPassword = request.getParameter("userEditPassword");
		String userEditName = request.getParameter("userEditName");
		String idStr = request.getParameter("editId");

		//編集対象のユーザーIDの数値変換
		int userEditId = 0;
		try {
			userEditId = Integer.parseInt(idStr);
		} catch (NumberFormatException e) {
			//整数型に変換できない場合はユーザー一覧画面へ戻す
			request.setAttribute("errorMsg", "指定されたユーザーは利用できません。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		//DBから対象ユーザー情報を取得
		UserService userService = new UserService();
		User targetUser = userService.findById(userEditId);

		//対象ユーザーが存在しない場合
		if (targetUser == null) {
			request.setAttribute("errorMsg", "ユーザー情報が取得できませんでした。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		//管理者ユーザーの編集を禁止
		if (targetUser.getAuth() == 1) {
			request.setAttribute("errorMsg", "管理者ユーザーは編集できません。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		//入力された編集内容を保持
		targetUser.setLoginId(userEditLoginId);
		targetUser.setPassword(userEditPassword);
		targetUser.setName(userEditName);
		request.setAttribute("targetUser", targetUser);

		//バリデーション
		Validation validation = new Validation();
		validation.isBlank("ログインID", userEditLoginId);
		validation.isBlank("パスワード", userEditPassword);
		validation.isBlank("お名前", userEditName);
		validation.length("ログインID", userEditLoginId, 1, 8);
		validation.length("パスワード", userEditPassword, 2, 10);
		validation.length("お名前", userEditName, 1, 10);

		//入力値エラーがあった場合
		if (validation.hasErrorMsg()) {
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			return "/admin/adminUserEdit";
		}

		//ログインIDの重複チェック
		boolean available = userService.isLoginIdAvailableForUpdate(userEditId, userEditLoginId);

		//ログインIDが既に使用されている場合
		if (!available) {
			request.setAttribute("editError", "既に使用されているログインIDです。");
			return "/admin/adminUserEdit";
		}

		//ユーザー情報の更新
		boolean result = userService.updateUser(targetUser);

		//更新に失敗した場合
		if (!result) {
			request.setAttribute("editError", "ユーザー情報の更新に失敗しました。");
			return "/admin/adminUserEdit";
		}

		//更新に成功した場合
		request.setAttribute("targetName", userEditName);
		return "/admin/adminUserEditDone";
	}
}
