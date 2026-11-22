package action.user;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import action.Action;
import validation.Validation;

//ユーザー情報を変更するクラス
public class EditAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		// ユーザーが入力した値を取得 
		String editLoginId = request.getParameter("editLoginId");
		String editPassword = request.getParameter("editPassword");
		String editName = request.getParameter("editName");

		// バリデーション 
		Validation validation = new Validation();
		validation.isBlank("ログインID", editLoginId);
		validation.isBlank("パスワード", editPassword);
		validation.isBlank("お名前", editName);
		validation.length("ログインID", editLoginId, 1, 8);
		validation.length("パスワード", editPassword, 2, 10);
		validation.length("お名前", editName, 1, 10);

		// 入力値エラーがあった場合、edit.jspに戻る。
		if (validation.hasErrorMsg()) {
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			return "/user/edit";
		} else {
			// 変更後の値をリクエストスコープへ保存して確認画面へ 
			request.setAttribute("editLoginId", editLoginId);
			request.setAttribute("editName", editName);
			request.setAttribute("editPassword", editPassword);
			return "/user/editConfirm";
		}
	}

}
