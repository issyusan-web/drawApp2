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
import action.admin.UserListAction;
import action.draw.DrawDeleteAction;
import action.draw.DrawExecuteAction;
import action.draw.DrawInitializeAction;
import action.draw.DrawListAction;
import action.target.TargetAllDeleteAction;
import action.target.TargetRegisterAction;
import action.target.TargetSelectDeleteAction;
import action.target.TargetSelectDeleteConfirmAction;
import action.target.TargetSelectDeleteExecuteAction;
import action.user.DeleteExecuteAction;
import action.user.EditConfirmAction;
import action.user.EditExecuteAction;
import action.user.RegisterConfirmAction;
import action.user.RegisterExecuteAction;

//各リクエストを受け取り、処理の実行や画面遷移を管理するクラス
@WebServlet("/draw/*")
public class FrontController extends HttpServlet {

	//リクエストのパスと、それに対応するActionインスタンスを格納するMap
	private final Map<String, Action> actions = new HashMap<>();

	//Servletが生成されたときに1回だけ実行されるメソッド
	//機能が増えるごとに、リクエストのパスと、それに対応するActionインスタンスをMapに登録する
	@Override
	public void init() {
		//ログイン処理
		actions.put("/login", new LoginAction());
		//ログアウト処理
		actions.put("/logout", new LogoutAction());
		//新規登録内容の確認処理
		actions.put("/register", new RegisterConfirmAction());
		//新規登録実行処理
		actions.put("/registerConfirm", new RegisterExecuteAction());
		//ユーザー情報編集内容の確認処理
		actions.put("/edit", new EditConfirmAction());
		//ユーザー情報更新実行処理
		actions.put("/editConfirm", new EditExecuteAction());
		//ユーザー情報削除処理
		actions.put("/delete", new DeleteExecuteAction());
		//抽選対象登録処理
		actions.put("/targetRegister", new TargetRegisterAction());
		//抽選対象選択削除処理
		actions.put("/targetSelectDeleteConfirm", new TargetSelectDeleteExecuteAction());
		//抽選対象全削除処理
		actions.put("/allDelete", new TargetAllDeleteAction());
		//くじ引き削除処理
		actions.put("/drawDelete", new DrawDeleteAction());
		//抽選処理
		actions.put("/random", new DrawExecuteAction());
		//管理者用・ユーザー情報編集内容の確認処理
		actions.put("/adminUserEdit", new AdminUserEditConfirmAction());
		//管理者用・ユーザー情報更新実行処理
		actions.put("/adminUserEditConfirm", new AdminUserEditExecuteAction());
		//管理者用・ユーザー情報削除実行処理
		actions.put("/adminUserDeleteConfirm", new AdminUserDeleteExecuteAction());
	}

	//GETリクエストを受け取り、パスに応じた処理や画面遷移を行うメソッド
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//リクエストURLの「/draw」より後ろのパスを取得
		String pathInfo = request.getPathInfo();
		//パスが指定されていない場合は404エラーを表示
		if (pathInfo == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//ログインチェック
		//アプリ説明画面、ログイン画面、新規登録画面は未ログインでもアクセスできる
		//未ログインでそれ以外のパスにアクセスした場合は、アプリ説明画面へリダイレクトする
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
		String nextPath;

		try {
			//リクエストのパスに応じた処理を行い、遷移先のパスをnextPathに格納する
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

			//遷移先が指定されていない場合は処理を終了する
			if (nextPath == null) {
				return;
			}

			//nextPathを使って遷移先のJSPを指定し、フォワードする
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp" + nextPath + ".jsp");
			rd.forward(request, response);

		} catch (Exception e) {
			handleException(request, response, e);
			return;
		}
	}

	//POSTリクエストを受け取り、対応するActionを実行するメソッド
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//リクエストURLの「/draw」より後ろのパスを取得
		String pathInfo = request.getPathInfo();
		//パスが指定されていない場合は404エラーを表示
		if (pathInfo == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		//ログインチェック
		//ログイン処理、新規登録内容の確認処理、新規登録実行処理は未ログインでも実行できる
		//未ログインでそれ以外のパスにアクセスした場合は、アプリ説明画面へリダイレクトする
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
		String nextPath;

		//リクエストのパスに対応するActionインスタンスをMapから取得する
		Action action = actions.get(pathInfo);
		//Mapに対応するActionが登録されていない場合は404エラーを表示
		if (action == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		try {
			//Actionのexecuteメソッドを実行し、遷移先のパスを取得する
			nextPath = action.execute(request, response);
			//遷移先が指定されていない場合は処理を終了する
			if (nextPath == null) {
				return;
			}

			//nextPathを使って遷移先のJSPを指定し、フォワードする
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp" + nextPath + ".jsp");
			rd.forward(request, response);

		} catch (Exception e) {
			handleException(request, response, e);
			return;
		}
	}

	//例外が発生したときに、エラー情報を出力し、エラー画面への遷移を行うメソッド
	private void handleException(HttpServletRequest request,
			HttpServletResponse response, Exception e)
			throws ServletException, IOException {

		//開発者向けのエラー情報を出力
		e.printStackTrace();

		//レスポンスがまだ確定していない場合はエラー画面へ遷移する
		if (!response.isCommitted()) {
			//利用者向けのエラーメッセージ
			request.setAttribute("msg",
					"処理中にエラーが発生しました。");

			//HTTPステータスコードを500に設定
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/jsp/error.jsp");
			rd.forward(request, response);
		}
	}

}
