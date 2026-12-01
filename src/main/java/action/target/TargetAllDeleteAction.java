package action.target;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.admin.DrawListAction;
import domain.User;
import service.DrawService;
import service.TargetService;

//指定されたくじ引きの抽選対象を全て削除するactionクラス
public class TargetAllDeleteAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//パラメーターを取得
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
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();
		
		DrawService drawService = new DrawService();
		boolean result = drawService.isDrawOwnedByUser(drawId, userId);

		if (!result) {
		    request.setAttribute("msg", "指定されたくじ引きは利用できません。");
		    new DrawListAction().execute(request, response);
		    return "/target/delete";
		}
		

		//serviceを呼ぶ
		TargetService targetService = new TargetService();
		int count = targetService.deleteAllTargets(drawId);
		if (count > 0) {
			request.setAttribute("msg", count + "件削除成功");
			return "/target/targetDeleteDone";
		} else {
			request.setAttribute("msg", "削除対象がありません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

	}
}
