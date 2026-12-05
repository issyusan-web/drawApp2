package action;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//ログアウトリクエストを処理するクラス
public class LogoutAction implements Action {

	//セッションを破棄し、アプリ説明画面へリダイレクトするメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// セッションオブジェクト取得（無ければnull）
		HttpSession session = request.getSession(false);
		//セッションが存在する場合は破棄する
		if (session != null) {
			session.invalidate();
		}
		//アプリ説明画面へリダイレクトする
		response.sendRedirect(request.getContextPath() + "/draw/about");
		return null;
	}

}
