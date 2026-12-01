package action.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import domain.DrawTarget;
import domain.User;
import service.DrawService;
import service.TargetService;

//対象者一覧を取得し、リクエストスコープに保存するクラス
public class TargetListAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");
		// ログインユーザーのIDを取得
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();

		//ユーザーが選択したくじ引きのIDを取得する
		int drawId = 0;
		try {
			drawId = Integer.parseInt(request.getParameter("drawId"));
		} catch (NumberFormatException e) {
			request.setAttribute("msg", "指定されたくじ引きは利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		// 所有者チェック
		DrawService drawService = new DrawService();
		boolean result = drawService.isDrawOwnedByUser(drawId, userId);

		if (!result) {
			request.setAttribute("msg", "指定されたくじ引きは利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//service呼び出し
		TargetService targetService = new TargetService();
		//くじ引きIDを元に対象者一覧を取得する
		List<DrawTarget> targetsList = targetService.getTargetsByDrawId(drawId);
		//対象者一覧のリストをリクエストスコープに格納
		request.setAttribute("targetsList", targetsList);
		return "/target/targetSelectDelete";

	}
}
