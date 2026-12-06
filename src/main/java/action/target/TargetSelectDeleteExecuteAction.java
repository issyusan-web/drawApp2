package action.target;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.draw.DrawListAction;
import domain.DrawTarget;
import domain.User;
import service.DrawService;
import service.TargetService;

//選択された抽選対象の削除を実行するActionクラス
public class TargetSelectDeleteExecuteAction implements Action {
	//選択された抽選対象の存在と所有者を確認し、削除処理を実行するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		// ログインユーザーのIDを取得
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();

		//渡されたtargetIdを取得
		String targetIdStr = request.getParameter("targetId");
		int targetId = 0;
		//targetIdをintに変換
		try {
			targetId = Integer.parseInt(targetIdStr);
		} catch (NumberFormatException e) {
			//整数型に変換できない場合はくじ引きの選択画面へ戻す
			request.setAttribute("msg", "指定された抽選対象は利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//取得したtargetIdを元に、そのtargetIdの情報を取得
		TargetService targetService = new TargetService();
		DrawTarget target = targetService.findTargetById(targetId);

		//対象者の存在チェック
		if (target == null) {
			request.setAttribute("msg", "指定された抽選対象は利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//取得した対象者情報からくじ引きIDを取得
		int drawId = target.getDrawId();

		//所有者チェック
		DrawService drawService = new DrawService();
		boolean result = drawService.isDrawOwnedByUser(drawId, userId);

		//指定されたくじ引きを所有していない場合
		if (!result) {
			request.setAttribute("msg", "指定された抽選対象は利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//削除処理の実行
		int deleteResult = targetService.deleteTargetByTargetId(targetId);
		//削除が失敗した時
		if (deleteResult != 1) {
			request.setAttribute("msg", "登録情報の削除に失敗しました。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		} else {
			//削除が成功した時
			request.setAttribute("msg", "1件の削除に成功しました。");
			return "/target/targetDeleteDone";
		}
	}
}
