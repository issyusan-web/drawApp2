package action.draw;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import domain.Draw;
import domain.User;
import service.DrawService;

//くじ引き一覧を取得し、リクエストスコープに保存するクラス
public class DrawListAction implements Action {
	//ログイン中のユーザーが所有するくじ引き一覧を取得し、リクエストスコープに保存するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");
		
		//スコープからユーザーIDを取得
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();
		
		//serviceの呼び出し
		DrawService drawService = new DrawService();
		//ユーザーIDを元に、全くじ引きを取得する
		List<Draw> drawsList = drawService.getDrawsByUserId(userId);
		
		//取得した情報をリクエストスコープへ保存
		request.setAttribute("drawsList", drawsList);
		
		return null;
	}

}
