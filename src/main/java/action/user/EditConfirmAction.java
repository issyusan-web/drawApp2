package action.user;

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

//ユーザー情報の変更内容を確認するクラス
public class EditConfirmAction implements Action {
	//ユーザーが入力した変更内容をチェックして、問題なければ変更内容の確認画面へ遷移するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		// ユーザーが入力した値を取得 
		String editLoginId = request.getParameter("editLoginId");
		String editPassword = request.getParameter("editPassword");
		String editName = request.getParameter("editName");

		//未入力の項目がないか、入力された文字数が適切かを確認する
		Validation validation = new Validation();
		validation.isBlank("ログインID", editLoginId);
		validation.isBlank("パスワード", editPassword);
		validation.isBlank("お名前", editName);
		validation.length("ログインID", editLoginId, 1, 8);
		validation.length("パスワード", editPassword, 2, 10);
		validation.length("お名前", editName, 1, 10);

		//入力内容に問題がある場合はエラーメッセージを用意して編集画面へ戻す
		if (validation.hasErrorMsg()) {
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			return "/user/edit";

		} else {
			// ログイン中のユーザーIDを取得
			HttpSession session = request.getSession(false);
			User user = (User) session.getAttribute("user");
			int id = user.getId();

			//変更後のログインIDが他のユーザーに使われていないか確認する
			UserService userService = new UserService();
			boolean result = userService.isLoginIdAvailableForUpdate(id, editLoginId);

			//他のユーザーが使用しているログインIDの場合はエラーメッセージを用意して編集画面へ戻す
			if (!result) {
				validation.addErrorMsg("入力いただいた ID「" + editLoginId + "」はすでに使われています");
				request.setAttribute("errorMsg", validation.getErrorMsgList());
				return "/user/edit";
			}

			//変更後のユーザー情報をリクエストスコープに格納し、変更内容の確認画面へ遷移する
			request.setAttribute("editLoginId", editLoginId);
			request.setAttribute("editName", editName);
			request.setAttribute("editPassword", editPassword);
			return "/user/editConfirm";
		}
	}

}
