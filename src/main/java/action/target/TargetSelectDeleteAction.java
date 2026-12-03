package action.target;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.admin.DrawListAction;
import action.admin.TargetListAction;
import domain.User;
import service.DrawService;

//削除対象者の選択画面を表示するActionクラス
public class TargetSelectDeleteAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//セッションからログインユーザーのIDを取得
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();

		//drawIdを取得
		String drawIdStr = request.getParameter("drawId");
		int drawId = 0;
		try {
			drawId = Integer.parseInt(drawIdStr);
		} catch (NumberFormatException e) {
			request.setAttribute("msg", "指定されたくじ引きは利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//所有者チェック
		DrawService drawService = new DrawService();
		boolean result = drawService.isDrawOwnedByUser(drawId, userId);

		if (!result) {
			request.setAttribute("msg", "指定されたくじ引きは利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//drawIdをリクエストスコープに格納
		request.setAttribute("drawId", drawId);
		//TargetListAction を呼び出す
		new TargetListAction().execute(request, response);

		//削除対象者の選択画面へ遷移
		return "/target/targetSelectDelete";
	}
}