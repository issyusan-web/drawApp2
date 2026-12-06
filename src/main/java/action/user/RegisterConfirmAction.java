package action.user;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import action.Action;
import domain.User;
import service.UserService;
import validation.Validation;

//新規ユーザー登録の入力内容を確認するクラス
public class RegisterConfirmAction implements Action {
	//ユーザーが入力した情報をチェックして、問題なければ内容確認画面へ移動するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//ユーザーが入力した情報を取得 
		String loginId = request.getParameter("loginId");
		String password = request.getParameter("password");
		String name = request.getParameter("name");

		//未入力の項目がないか、入力された文字数が適切かを確認する
		Validation validation = new Validation();
		validation.isBlank("ユーザーID", loginId);
		validation.isBlank("パスワード", password);
		validation.isBlank("お名前", name);
		validation.length("ユーザーID", loginId, 1, 8);
		validation.length("パスワード", password, 2, 10);
		validation.length("お名前", name, 1, 10);

		//入力値エラーがあった場合 
		if (validation.hasErrorMsg()) {
			//リクエストスコープにエラーメッセージを格納
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			//新規登録画面に戻して、再入力を促す
			return "/user/register";
		}

		//入力されたログインIDが既に使われていないか確認する
		UserService userService = new UserService();
		//使用されていなければtrue、使用されていればfalseがresultに格納される
		boolean result = userService.isLoginIdAvailable(loginId);

		//ログインIDが使用されていない場合
		if (result) {
			//入力された情報をUserインスタンスに格納する
			User user = new User(loginId, password, name);
			//リクエストスコープにユーザー情報を格納する
			request.setAttribute("user", user);
			//新規登録内容の確認画面へ遷移する
			return "/user/registerConfirm";
		} else {
			//ログインIDが既に使用されている場合はエラーメッセージを用意する
			validation.addErrorMsg("入力いただいた ID「" + loginId + "」 はすでに使われています");
			//リクエストスコープにエラーメッセージを格納
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			//新規登録画面に戻して、再入力を促す
			return "/user/register";
		}
	}

}
