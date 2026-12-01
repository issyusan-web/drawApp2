package action.draw;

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

public class DrawDeleteAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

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

		int deleteResult = drawService.deleteDraw(drawId);
		if (deleteResult != 1) {
			request.setAttribute("msg", "登録情報の削除に失敗しました。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		} else {
			//削除が成功した時
			request.setAttribute("msg", "くじ引きの削除に成功しました。");
			return "/target/targetDeleteDone";
		}
	}
}
