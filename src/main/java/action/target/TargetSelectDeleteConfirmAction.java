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

//DBから選択した対象者の情報を取得するactionクラス
public class TargetSelectDeleteConfirmAction implements Action {
	//選択された対象者の情報を取得し、所有者を確認して削除確認画面へ遷移するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");
		// ログインユーザーのIDを取得
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();

		//渡されたtargetIdの取得
		String targetIdStr = request.getParameter("targetId");
		int targetId = 0;
		try {
			targetId = Integer.parseInt(targetIdStr);
		} catch (NumberFormatException e) {
			//整数型に変換できない場合はくじ引きの選択画面へ戻す
			request.setAttribute("msg", "指定された抽選対象は利用できません。");
			new DrawListAction().execute(request, response);
			return "/target/delete";
		}

		//serviceを呼んで、取得したtargetIdの対象者情報を取得する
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

		//対象者情報をリクエストスコープに格納
		request.setAttribute("target", target);
		return "/target/targetSelectDeleteConfirm";
	}
}
