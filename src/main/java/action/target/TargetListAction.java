package action.target;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import action.Action;
import domain.DrawTarget;
import service.TargetService;

//対象者一覧を取得し、リクエストスコープに保存するクラス
public class TargetListAction implements Action {
	//くじ引きIDを元に対象者一覧を取得し、リクエストスコープに保存するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//リクエストスコープから検証済みのくじ引きIDを取得する
		int drawId = (Integer) request.getAttribute("drawId");

		//service呼び出し
		TargetService targetService = new TargetService();
		//くじ引きIDを元に対象者一覧を取得する
		List<DrawTarget> targetsList = targetService.getTargetsByDrawId(drawId);
		//対象者一覧のリストをリクエストスコープに格納
		request.setAttribute("targetsList", targetsList);
		return null;

	}
}
