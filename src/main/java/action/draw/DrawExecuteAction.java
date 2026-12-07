package action.draw;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import action.Action;
import domain.DrawTarget;
import service.TargetService;

//抽選対象一覧からランダムに当選者を選ぶクラス
public class DrawExecuteAction implements Action {
	//前回の当選者を終了メンバーに移動し、新しい当選者を選ぶメソッド
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//セッションの取得
		HttpSession session = request.getSession(false);

		//終了したメンバーを保存するListを取得
		//型の安全性を確認できないキャストに対するコンパイラの警告を抑制する
		@SuppressWarnings("unchecked")
		List<DrawTarget> finishedTargetList = (List<DrawTarget>) session.getAttribute("finishedTargetList");
		//まだListが無ければ作成
		if (finishedTargetList == null) {
			finishedTargetList = new ArrayList<>();
		}

		//前回の currentChoice を終了メンバーに移動
		DrawTarget previousChoice = (DrawTarget) session.getAttribute("currentChoice");
		//終了した人がいれば、Listに追加
		if (previousChoice != null) {
			finishedTargetList.add(previousChoice);
			session.removeAttribute("currentChoice");
		}
		// 更新してセッションに戻す
		session.setAttribute("finishedTargetList", finishedTargetList);

		//対象情報が入ったListをスコープから取得
		//型の安全性を確認できないキャストに対するコンパイラの警告を抑制する
		@SuppressWarnings("unchecked")
		List<DrawTarget> targetsList = (List<DrawTarget>) session.getAttribute("targetsList");
		if (targetsList == null || targetsList.isEmpty()) {
			request.setAttribute("choiceError", "全てのメンバーを選び終わりました。");
			return "/draw";
		}

		//新しい当選者をランダムに選ぶ
		TargetService targetService = new TargetService();
		//削除された対象の要素が返ってくる
		DrawTarget choiceTarget = targetService.randomChoice(targetsList);

		//当選者を取得できなかった場合
		if (choiceTarget == null) {
			request.setAttribute("choiceError", "全てのメンバーを選び終わりました。");
			return "/draw";
		}

		//更新されたリストをセッションスコープに保存
		session.setAttribute("targetsList", targetsList);
		//削除された対象者をリクエストスコープに保存
		request.setAttribute("choiceTarget", choiceTarget);
		//次回の抽選時に、終了者として扱うためにセッションに保存
		session.setAttribute("currentChoice", choiceTarget);
		return "/draw";
	}
}
