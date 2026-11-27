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

//ユーザー情報の変更を実行するクラス
public class EditConfirmAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//入力情報の取得。
		String loginId = request.getParameter("editLoginId");
		String password = request.getParameter("editPassword");
		String name = request.getParameter("editName");

		// 更新後の会員情報をDomainに格納
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		User newUser = new User(user.getId(), loginId, password, name, user.getAuth());

		UserService userService = new UserService();
		boolean result = userService.updateUser(newUser);

		// 更新に成功した場合はresultにtrueが格納されている
		if (result) {
			//更新された情報をスコープに保存
			session.setAttribute("user", newUser);
			return "/user/editDone";
		} else {
			// 会員情報の更新に失敗した場合はエラーメッセージを用意して編集画面へ戻す
			request.setAttribute("editError", "ユーザー情報の更新に失敗しました。");
			return "/user/edit";
		}
	}

}
