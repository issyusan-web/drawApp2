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

//ユーザー情報の変更を実行するクラス
public class EditExecuteAction implements Action {
	//ユーザー情報を更新し、更新結果に応じた画面へ遷移するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//変更内容の確認画面から送信されたユーザー情報を取得する
		String loginId = request.getParameter("editLoginId");
		String password = request.getParameter("editPassword");
		String name = request.getParameter("editName");

		//未入力の項目がないか、入力された文字数が適切かを確認する
		Validation validation = new Validation();
		validation.isBlank("ログインID", loginId);
		validation.isBlank("パスワード", password);
		validation.isBlank("お名前", name);
		validation.length("ログインID", loginId, 1, 8);
		validation.length("パスワード", password, 2, 10);
		validation.length("お名前", name, 1, 10);

		//入力内容に問題がある場合はエラーメッセージを用意して編集画面へ戻す
		if (validation.hasErrorMsg()) {
		    request.setAttribute("errorMsg", validation.getErrorMsgList());
		    return "/user/edit";
		}
		
		//セッションからログイン中のユーザー情報を取得する
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");

		//変更後のログインIDが他のユーザーに使われていないか確認する
		UserService userService = new UserService();
		boolean result = userService.isLoginIdAvailableForUpdate(user.getId(), loginId);

		//他のユーザーが使用しているログインIDの場合はエラーメッセージを用意して編集画面へ戻す
		if (!result) {
		    validation.addErrorMsg("入力いただいた ID「" + loginId + "」はすでに使われています");
		    request.setAttribute("errorMsg", validation.getErrorMsgList());
		    return "/user/edit";
		}

		//変更後のユーザー情報を新しいUserインスタンスに格納する
		User newUser = new User(user.getId(), loginId, password, name, user.getAuth());

		//UserServiceに変更後のユーザー情報を渡し、DBの情報を更新する
		result = userService.updateUser(newUser);
		
		//ユーザー情報の更新に成功した場合
		if (result) {
			//セッションに保存されているユーザー情報を変更後の情報に置き換える
			session.setAttribute("user", newUser);
			//変更完了画面へ遷移する
			return "/user/editDone";
		} else {
			//ユーザー情報の更新に失敗した場合はエラーメッセージを用意して編集画面へ戻す
			request.setAttribute("editError", "ユーザー情報の更新に失敗しました。");
			return "/user/edit";
		}
	}

}
