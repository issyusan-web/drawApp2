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

//ログイン中のユーザー自身の登録情報を削除するクラス
public class DeleteExecuteAction implements Action {
	//ログイン中のユーザー情報をDBから削除し、削除結果に応じた画面へ遷移するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//セッションからログイン中のユーザー情報を取得する
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		
		//管理者ユーザーの場合は削除を禁止し、エラーメッセージを用意して削除確認画面へ戻す
		if (user.getAuth() == 1) {
		    request.setAttribute("deleteError", "管理者ユーザーは削除できません。");
		    return "/user/deleteConfirm";
		}
		
		//ログイン中のユーザーIDを取得する
		int id = user.getId();

		//UserServiceにユーザーIDを渡し、DBからユーザー情報を削除する
		UserService userService = new UserService();
		boolean result = userService.deleteUser(id);

		//ユーザー情報の削除に成功した場合
		if (result) {
			//セッションを破棄してログアウト状態にする
			session.invalidate();
			//削除完了画面へ遷移する
			return "/user/deleteDone";
		} else {
			// 削除に失敗した場合、エラーメッセージを用意して削除確認画面へ戻す
			request.setAttribute("deleteError", "登録情報の削除に失敗しました。");
			return "/user/deleteConfirm";
		}
	}
}
