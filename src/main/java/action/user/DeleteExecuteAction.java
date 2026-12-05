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

//ユーザーを削除するクラス
public class DeleteExecuteAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//ユーザーIDの取得
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int id = user.getId();

		// 削除したユーザー情報のloginIdをDomainに格納
		UserService userService = new UserService();
		boolean result = userService.deleteUser(id);

		// 削除が成功した場合はresultにtrueが格納されている
		if (result) {
			// セッションの破棄
			session.invalidate();
			return "/user/deleteDone";
		} else {
			// 削除に失敗した場合、エラーメッセージを用意して削除確認画面へ戻す
			request.setAttribute("deleteError", "登録情報の削除に失敗しました。");
			return "/user/deleteConfirm";
		}
	}
}
