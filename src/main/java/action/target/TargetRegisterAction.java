package action.target;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import action.draw.DrawListAction;
import domain.Draw;
import domain.DrawTarget;
import domain.User;
import service.DrawService;
import service.TargetService;
import validation.Validation;

//抽選対象を新規に登録するactionクラス
public class TargetRegisterAction implements Action {
	//入力された情報をチェックし、抽選対象を登録するメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//ユーザーIDの取得→これでどのユーザーが操作してるか決まる
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		int userId = user.getId();

		//入力された抽選対象たちを取得
		//複数の値が取得できるので、配列で受け取る
		String[] names = request.getParameterValues("name");
		//配列をListに変換
		List<String> nameList = new ArrayList<>();
		if (names != null) {
			nameList = new ArrayList<>(Arrays.asList(names));
		}

		//入力された名前が保存されたListの中身をバリデーションする
		Validation validation = new Validation();
		nameList = validation.isBlank(nameList);

		// 空入力のみだった場合
		if (nameList.isEmpty()) {
			request.setAttribute("msg", "名前が1件も入力されていません。");
			new DrawListAction().execute(request, response);
			return "/target/targetRegister";
		}

		//新規作成または既存のくじ引きの選択
		int drawId = 0;
		//新規に作成するくじ引きの名前を取得
		String drawName = request.getParameter("drawName");
		DrawService drawService = new DrawService();
		//値が入っていれば、DBへ登録する処理を行う
		if (drawName != null && !drawName.isBlank()) {
			//Domainに格納
			Draw draw = new Draw(drawName, userId);
			//serviceのメソッドにDomainを渡す
			drawId = drawService.createDraw(draw);
		} else {
			try {
				//drawNameが空なら、既存のくじ引きが選択されてるはずなので、drawIDを取得する
				drawId = Integer.parseInt(request.getParameter("drawId"));
			} catch (NumberFormatException e) {
				request.setAttribute("msg", "くじ引きを正しく選択してください。");
				new DrawListAction().execute(request, response);
				return "/target/targetRegister";
			}

			//所有者チェック
			boolean result = drawService.isDrawOwnedByUser(drawId, userId);
			if (!result) {
				request.setAttribute("msg", "指定されたくじ引きは利用できません。");
				new DrawListAction().execute(request, response);
				return "/target/targetRegister";
			}
		}

		// Serviceに渡すDomainのListを作成
		List<DrawTarget> targets = new ArrayList<DrawTarget>();

		// Domainに抽選対象者名とくじ引きIDを格納する
		for (String name : nameList) {
			//ユーザーが入力した名前とくじ引きIDをそれぞれセットし、Listに追加
			DrawTarget target = new DrawTarget(name, drawId);
			targets.add(target);
		}

		//INSERTするためのserviceを呼び出す
		TargetService targetService = new TargetService();
		//IDと名前がセットされたdomainインスタンスたちが保存されたListを渡す
		//成功した件数が返ってくる
		int count = targetService.registerTargets(targets);
		//登録結果に応じたメッセージをリクエストスコープに格納
		if (count > 0) {
			request.setAttribute("msg", count + "件登録成功");
			return "/target/targetRegisterDone";
		} else {
			request.setAttribute("msg", "全件登録失敗");
			// くじ引き一覧を再取得して登録画面に戻る
			new DrawListAction().execute(request, response);
			return "/target/targetRegister";
		}
	}

}
