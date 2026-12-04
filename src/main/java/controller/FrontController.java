package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.LoginAction;
import action.LogoutAction;
import action.admin.AdminUserDeleteAction;
import action.admin.AdminUserDeleteExecuteAction;
import action.admin.AdminUserEditAction;
import action.admin.AdminUserEditConfirmAction;
import action.admin.AdminUserEditExecuteAction;
import action.admin.DrawListAction;
import action.admin.UserListAction;
import action.draw.DrawDeleteAction;
import action.draw.DrawInitializeAction;
import action.draw.RandomAction;
import action.target.TargetAllDeleteAction;
import action.target.TargetRegisterAction;
import action.target.TargetSelectDeleteAction;
import action.target.TargetSelectDeleteConfirmAction;
import action.target.TargetSelectDeleteExecuteAction;
import action.user.DeleteAction;
import action.user.EditAction;
import action.user.EditConfirmAction;
import action.user.RegisterAction;
import action.user.RegisterConfirmAction;

@WebServlet("/draw/*")
public class FrontController extends HttpServlet {

	//パスに対応してるインスタンスを生成し、格納するMap
	private Map<String, Action> actions = new HashMap<>();

	//Servletが生成されたときに１回だけ実行されるメソッド
	//機能が増えるごとに、Mapにパスとインスタンスを格納していく
	@Override
	public void init() {
		//ログイン処理
		actions.put("/login", new LoginAction());
		//ログアウト処理
		actions.put("/logout", new LogoutAction());
		//新規登録処理
		actions.put("/register", new RegisterAction());
		//新規登録内容確認処理
		actions.put("/registerConfirm", new RegisterConfirmAction());
		//ユーザー情報更新処理
		actions.put("/edit", new EditAction());
		//ユーザー情報更新確認処理
		actions.put("/editConfirm", new EditConfirmAction());
		//ユーザー情報削除処理
		actions.put("/delete", new DeleteAction());
		//抽選対象登録処理
		actions.put("/targetRegister", new TargetRegisterAction());
		//抽選対象選択削除処理
		actions.put("/targetSelectDeleteConfirm", new TargetSelectDeleteExecuteAction());
		//抽選対象全削除処理
		actions.put("/allDelete", new TargetAllDeleteAction());
		//くじ引き削除処理
		actions.put("/drawDelete", new DrawDeleteAction());
		//抽選処理
		actions.put("/random", new RandomAction());
		//管理者用・ユーザー情報編集内容の確認処理
		actions.put("/adminUserEdit", new AdminUserEditConfirmAction());
		//管理者用・ユーザー情報更新実行処理
		actions.put("/adminUserEditConfirm", new AdminUserEditExecuteAction());
		//管理者用・ユーザー情報削除実行処理
		actions.put("/adminUserDeleteConfirm", new AdminUserDeleteExecuteAction());
	}

	//画面遷移用メソッド
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//*の値を取得
		String pathInfo = request.getPathInfo();
		//何も無ければ404を表示
		if (pathInfo == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//ログインチェック
		//ログインしていない場合、
		//pathInfoの値が、about、login、registerでないなら、aboutにリダイレクトする
		//その3つのページはログインしていなくてもアクセスできるということ
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("user") == null) {
			if (!"/about".equals(pathInfo)
					&& !"/login".equals(pathInfo)
					&& !"/register".equals(pathInfo)) {
				response.sendRedirect(request.getContextPath() + "/draw/about");
				return;
			}
		}

		//遷移先のパスが入る変数
		String nextPath = "";

		try {
			//pathInfoの中身を判定後、遷移先のパスを格納
			switch (pathInfo) {

			//アプリ説明画面を表示
			case "/about":
				nextPath = "/about";
				break;
			//マイページを表示
			case "/myPage":
				nextPath = "/myPage";
				break;
			//管理ページを表示
			case "/admin":
				new DrawListAction().execute(request, response);
				nextPath = "/admin";
				break;
			//抽選ページを表示
			case "/home":
				nextPath = new DrawInitializeAction().execute(request, response);
				break;

			//ログイン画面を表示
			case "/login":
				nextPath = "/login";
				break;
			//ユーザー新規登録画面を表示
			case "/register":
				nextPath = "/user/register";
				break;
			//ユーザー情報更新画面を表示
			case "/edit":
				nextPath = "/user/edit";
				break;
			//ユーザー情報削除画面を表示
			case "/delete":
				nextPath = "/user/deleteConfirm";
				break;
			//くじ引き対象登録画面を表示
			case "/targetRegister":
				new DrawListAction().execute(request, response);
				nextPath = "/target/targetRegister";
				break;

			//何を削除するかを選ぶ画面を表示
			case "/target/delete":
				new DrawListAction().execute(request, response);
				nextPath = "/target/delete";
				break;
			//削除対象者の選択画面を表示
			case "/target/selectDelete":
				nextPath = new TargetSelectDeleteAction().execute(request, response);
				break;
			//くじ引き対象削除確認画面を表示
			case "/target/targetSelectDeleteConfirm":
				nextPath = new TargetSelectDeleteConfirmAction().execute(request, response);
				break;
			//くじ引き対象全削除確認画面を表示
			case "/allDelete":
				nextPath = "/target/targetDeleteConfirm";
				break;
			//くじ引き削除確認画面を表示
			case "/drawDelete":
				nextPath = "/draw/drawDeleteConfirm";
				break;

			//管理者用・ユーザー一覧画面を表示
			case "/userList":
				new UserListAction().execute(request, response);
				//権限エラーなどでレスポンスが確定している場合は処理を終了
				if (response.isCommitted()) {
					return;
				}
				nextPath = "/admin/userAll";
				break;
			//管理者用・ユーザー編集画面を表示
			case "/adminUserEdit":
				nextPath = new AdminUserEditAction().execute(request, response);
				break;
			//管理者用・ユーザー削除確認画面を表示
			case "/adminUserDelete":
				nextPath = new AdminUserDeleteAction().execute(request, response);
				break;

			//どれにも当てはまらなければ404を表示
			default:
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
		} catch (Exception e) {
			handleException(request, response, e);
			return;
		}

		//遷移先が指定されていない場合は処理を終了
		if (nextPath == null) {
			return;
		}

		//nextPathを使ってJSPを表示する
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp" + nextPath + ".jsp");
		rd.forward(request, response);

	}

	//POSTリクエストを受け取り、対応するActionを実行するメソッド
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//*の値を取得
		String pathInfo = request.getPathInfo();
		//何も無ければ404を表示
		if (pathInfo == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//ログイン画面、新規登録画面、新規登録確認画面はログインしてなくても表示出来る処理
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("user") == null) {
			if (!"/login".equals(pathInfo)
					&& !"/register".equals(pathInfo)
					&& !"/registerConfirm".equals(pathInfo)) {
				response.sendRedirect(request.getContextPath() + "/draw/about");
				return;
			}
		}

		//遷移先のパスが入る変数
		String nextPath = "";

		//取得したパスに対応したインスタンスを格納する
		Action action = actions.get(pathInfo);
		//取得したパスが無ければ、nullが返ってくるので、その場合は404を表示
		if (action == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		try {
			//処理メソッドを実行し、遷移先のパスとなる文字列を取得
			nextPath = action.execute(request, response);
			//もしnextPathの中身がnullなら、処理を終了
			if (nextPath == null) {
				return;
			}
		} catch (Exception e) {
			handleException(request, response, e);
			return;
		}
		//nextPathを使ってJSPに遷移する
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp" + nextPath + ".jsp");
		rd.forward(request, response);

	}

	//共通の例外処理
	private void handleException(HttpServletRequest request,
			HttpServletResponse response, Exception e)
			throws ServletException, IOException {

		//開発者向けのエラー情報を出力
		e.printStackTrace();

		//利用者向けのエラーメッセージ
		request.setAttribute("msg",
				"処理中にエラーが発生しました。");

		//HTTPステータスコードを500に設定
		response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

		//既にレスポンスが確定していない場合にエラー画面へ遷移
		if (!response.isCommitted()) {
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp/error.jsp");
			rd.forward(request, response);
		}
	}

}
