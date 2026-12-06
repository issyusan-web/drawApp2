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

//管理者によるユーザー編集内容を検証し、確認画面を表示するクラス
public class AdminUserEditConfirmAction implements Action {
	//管理者権限と編集対象のユーザー情報を確認し、入力内容を検証して確認画面へ遷移するメソッド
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

		// リクエストパラメータを取得 
		String editLoginId = request.getParameter("editLoginId");
		String editPassword = request.getParameter("editPassword");
		String editName = request.getParameter("editName");
		String editId = request.getParameter("editId");

		//編集対象のユーザーIDの数値変換
		int userId = 0;
		try {
			userId = Integer.parseInt(editId);
		} catch (NumberFormatException e) {
			//整数型に変換できない場合はユーザー一覧画面へ戻す
			request.setAttribute("errorMsg", "指定されたユーザーは利用できません。");
			new UserListAction().execute(request, response);
			return "/admin/userAll";
		}

		//DBから対象ユーザー情報を取得
		UserService userService = new UserService();
		User targetUser = userService.findById(userId);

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
		targetUser.setLoginId(editLoginId);
		targetUser.setPassword(editPassword);
		targetUser.setName(editName);
		request.setAttribute("targetUser", targetUser);

		// バリデーション 
		Validation validation = new Validation();
		validation.isBlank("ログインID", editLoginId);
		validation.isBlank("パスワード", editPassword);
		validation.isBlank("お名前", editName);
		validation.length("ログインID", editLoginId, 1, 8);
		validation.length("パスワード", editPassword, 2, 10);
		validation.length("お名前", editName, 1, 10);

		// 入力値エラーがあった場合 
		if (validation.hasErrorMsg()) {
			request.setAttribute("errorMsg",
					validation.getErrorMsgList());
			return "/admin/adminUserEdit";
		}

		//ログインIDの重複チェック
		boolean result = userService.isLoginIdAvailableForUpdate(userId, editLoginId);

		//ログインIDが既に使用されている場合
		if (!result) {
			request.setAttribute("editError", "既に使用されているログインIDです。");
			return "/admin/adminUserEdit";
		}

		// 変更後の値をリクエストスコープへ保存して確認画面へ 
		request.setAttribute("userEditLoginId", editLoginId);
		request.setAttribute("userEditName", editName);
		request.setAttribute("userEditPassword", editPassword);
		request.setAttribute("editId", userId);
		return "/admin/adminUserEditConfirm";
	}
}
