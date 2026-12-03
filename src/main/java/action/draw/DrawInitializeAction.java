package action.draw;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.admin.DrawListAction;
import domain.DrawTarget;
import domain.User;
import service.DrawService;
import service.TargetService;

//抽選ページで使用する情報を取得するactionクラス
public class DrawInitializeAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//drawIdの取得
		String drawIdStr = request.getParameter("drawId");
		int drawId = 0;
		try {
			drawId = Integer.parseInt(drawIdStr);
		} catch (NumberFormatException e) {
			request.setAttribute("msg", "指定されたくじ引きは利用できません。");
			new DrawListAction().execute(request, response);
			return "/admin";
		}

		//所有者チェック
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();

		DrawService drawService = new DrawService();
		boolean result = drawService.isDrawOwnedByUser(drawId, userId);

		if (!result) {
			request.setAttribute("msg", "指定されたくじ引きは利用できません。");
			new DrawListAction().execute(request, response);
			return "/admin";
		}

		//service呼び出し
		TargetService targetService = new TargetService();
		//くじ引きIDを元に対象者一覧を取得する
		List<DrawTarget> targetsList = targetService.getTargetsByDrawId(drawId);

		//セッションスコープに情報を保存。
		session.setAttribute("drawId", drawId);
		session.setAttribute("targetsList", targetsList);
		// ここで過去の抽選結果をクリア
		session.removeAttribute("finishedTargetList");
		session.removeAttribute("currentChoice");

		return "/home";
	}
}