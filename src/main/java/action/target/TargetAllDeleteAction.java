package action.target;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.draw.DrawListAction;
import domain.User;
import service.DrawService;
import service.TargetService;

//指定されたくじ引きの抽選対象を全て削除するactionクラス
public class TargetAllDeleteAction implements Action {
	//くじ引きの所有者を確認し、抽選対象を全て削除するメソッド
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
			//整数型に変換できない場合は削除対象選択画面へ戻す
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

		//指定されたくじ引きを所有していない場合
		if (!result) {
		    request.setAttribute("msg", "指定されたくじ引きは利用できません。");
		    new DrawListAction().execute(request, response);
		    return "/target/delete";
		}
		

		//serviceを呼ぶ
		TargetService targetService = new TargetService();
		//指定されたくじ引きの抽選対象を全て削除し、削除件数を取得する
		int count = targetService.deleteAllTargets(drawId);
		//1件以上削除できた場合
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
