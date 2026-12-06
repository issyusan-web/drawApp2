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

//新規ユーザーの登録を実行するクラス
public class RegisterExecuteAction implements Action {
	//ユーザー情報をDBに登録し、登録結果に応じた画面へ遷移するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//新規登録確認画面から送信されたユーザー情報を取得する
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

		//ログインIDが既に使用されている場合
		if (!result) {
			//エラーメッセージを用意する
			validation.addErrorMsg("入力いただいた ID「" + loginId + "」 はすでに使われています");
			//リクエストスコープにエラーメッセージを格納
			request.setAttribute("errorMsg", validation.getErrorMsgList());
			//新規登録画面に戻して、再入力を促す
			return "/user/register";
		}

		//登録するユーザー情報をUserインスタンスに格納する 
		User user = new User(loginId, password, name);
		//UserServiceにユーザー情報を渡し、DBへの登録を行う
		result = userService.registerUser(user);

		//登録に成功した場合は登録完了画面へ遷移する
		if (result) {
			return "/user/registerDone";
		} else {
			//ユーザー情報の登録に失敗した場合はエラーメッセージを用意して新規登録画面へ戻す
			request.setAttribute("registerError", "新規会員登録に失敗しました。");
			return "/user/register";
		}
	}

}
