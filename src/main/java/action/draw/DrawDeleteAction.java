package action.draw;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import domain.User;
import service.DrawService;

//ログイン中のユーザーが所有するくじ引きを削除するクラス
public class DrawDeleteAction implements Action {
	//くじ引きの所有者を確認し、削除処理を行うメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//リクエストパラメータからくじ引きIDを取得し、整数型に変換する
		String drawIdStr = request.getParameter("drawId");
		int drawId = 0;
		try {
			drawId = Integer.parseInt(drawIdStr);
		} catch (NumberFormatException e) {
			//不正なくじ引きIDの場合は削除対象選択画面へ戻す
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

		//くじ引きを削除する
		int deleteResult = drawService.deleteDraw(drawId);
		//削除に失敗した場合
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
