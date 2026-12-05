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

//新規ユーザー登録するクラス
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

		// バリデーションで入力値チェック 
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

		
		// 新規登録したいユーザーが DB に既に存在するかチェック 
		UserService userService = new UserService();
		//ユーザーが存在すればfalse、しない場合はtrueが result に格納される
		boolean result = userService.isLoginIdAvailable(loginId);

		//resultの中身がtrueなら
		if (result) {
			//問題なければ、ユーザー情報を Domain に格納 
			User user = new User(loginId, password, name);
			// リクエストスコープに Domain を格納する
			request.setAttribute("user", user);
			return "/user/registerConfirm";
		} else {
			// 既にユーザーが存在する場合はエラーメッセージを用意
			validation.addErrorMsg("入力いただいた ID「" + loginId + "」 はすでに使われています");
			//リクエストスコープにエラーメッセージを格納
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			//新規登録画面に戻して、再入力を促す
			return "/user/register";
		}
	}

}
