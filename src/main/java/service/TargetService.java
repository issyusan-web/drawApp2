package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.DrawTargetDAO;
import domain.DrawTarget;
import dto.DrawTargetDTO;

//抽選対象に関するserviceクラス
public class TargetService {

	//抽選対象をDBに登録するメソッド
	public int registerTargets(List<DrawTarget> targets) throws SQLException {
		List<DrawTargetDTO> list = new ArrayList<>();
		for (DrawTarget tar : targets) {
			//受け取ったdomainからDTOを作成し、Listに追加
			DrawTargetDTO dto = new DrawTargetDTO(tar.getName(), tar.getDrawId());
			list.add(dto);
		}

		DrawTargetDAO dao = new DrawTargetDAO();
		//DAOのinsertメソッドを呼び出して、成功件数を返す
		int result = dao.insert(list);
		return result;
	}

	//くじ引きIDを元に対象者一覧を取得するメソッド
	public List<DrawTarget> getTargetsByDrawId(int drawId) throws SQLException {
		//DAOの呼び出し
		DrawTargetDAO dao = new DrawTargetDAO();
		//全件取得、戻り値はインスタンスが入ったリスト
		List<DrawTargetDTO> targetsList = dao.selectByDrawId(drawId);
		//Domain用のリスト作成
		List<DrawTarget> targets = new ArrayList<DrawTarget>();

		//取得したDTOをDomainに変換し、リストに格納する
		for (DrawTargetDTO dto : targetsList) {
			targets.add(new DrawTarget(dto.getId(), dto.getName(), dto.getDrawId()));
		}
		return targets;
	}

	//受け取ったIDを元に、DBから抽選対象の情報を1件取得するメソッド
	public DrawTarget findTargetById(int targetId) throws SQLException {
		DrawTargetDAO dao = new DrawTargetDAO();
		DrawTargetDTO dto = dao.selectById(targetId);

		//情報が取得出来ていればdomainを作成し返す
		if (dto != null) {
			DrawTarget target = new DrawTarget(dto.getId(), dto.getName(), dto.getDrawId());
			return target;
		} else {
			return null;
		}
	}

	//受け取ったIDを元に、抽選対象を1件削除するメソッド
	public int deleteTargetByTargetId(int targetId) throws SQLException {
		//DAOにIDを渡し、該当データを削除する
		DrawTargetDAO dao = new DrawTargetDAO();
		int result = dao.deleteByTargetId(targetId);

		//削除件数を返す（1件削除できた場合は1が返る）
		return result;
	}

	//指定されたくじ引きの抽選対象をすべて削除するメソッド
	public int deleteAllTargets(int drawId) throws SQLException {
		DrawTargetDAO dao = new DrawTargetDAO();
		//DAOのdeleteAllメソッドを呼び出して、成功件数を返す
		int result = dao.deleteAll(drawId);
		return result;
	}

	//抽選対象のリストからランダムに1件選択し、リストから取り除いて返すメソッド
	public DrawTarget randomChoice(List<DrawTarget> targets) {
		if (targets == null || targets.isEmpty()) {
			//リストがnullまたは空の場合はnullを返す
			return null; 
		}
		//0からListの要素数-1までのランダムな整数を生成
		int random = (int) (Math.random() * targets.size());
		//Listから要素を削除し、その削除された要素を返す
		return targets.remove(random);
	}
}
