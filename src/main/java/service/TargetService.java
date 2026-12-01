package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.DrawTargetDAO;
import domain.DrawTarget;
import dto.DrawTargetDTO;

//抽選対象に関するserviceクラス
public class TargetService {

	//DBに情報を追加するinsertメソッドを呼び出す。
	public int registerTargets(List<DrawTarget> targets) throws SQLException {
		List<DrawTargetDTO> list = new ArrayList<>();
		for (DrawTarget tar : targets) {
			//受け取ったdomainからDTOを作成し、Listに追加。
			DrawTargetDTO dto = new DrawTargetDTO(tar.getName(), tar.getDrawId());
			list.add(dto);
		}

		DrawTargetDAO dao = new DrawTargetDAO();
		//DAOのinsertメソッドを呼び出して、成功件数を返す。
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

		//取得した全件分のインスタンスを保存するDomainのListを準備
		for (DrawTargetDTO dto : targetsList) {
			targets.add(new DrawTarget(dto.getId(), dto.getName(), dto.getDrawId()));
		}
		return targets;
	}

	//受け取ったIDを元に、DBから１件分の情報を取得するメソッドを呼び出す。
	public DrawTarget findTargetById(int targetId) throws SQLException {
		DrawTargetDAO dao = new DrawTargetDAO();
		DrawTargetDTO dto = dao.selectById(targetId);

		//情報が取得出来ていればdomainを作成し返す。
		if (dto != null) {
			DrawTarget target = new DrawTarget(dto.getId(), dto.getName(), dto.getDrawId());
			return target;
		} else {
			return null;
		}
	}

	//抽選対象情報をIDを元に削除するメソッドを呼び出す
	public int deleteTargetByTargetId(int targetId) throws SQLException {
		//DAOにIDを渡し、該当データを削除する。
		DrawTargetDAO dao = new DrawTargetDAO();
		int result = dao.deleteByTargetId(targetId);

		//削除件数を返す（1件削除できた場合は1が返る）
		return result;
	}

	//抽選対象情報をすべて削除するメソッドを呼び出す
	public int deleteAllTargets(int drawId) throws SQLException{
		DrawTargetDAO dao = new DrawTargetDAO();
		//DAOのdeleteAllメソッドを呼び出して、成功件数を返す。
		int result = dao.deleteAll(drawId);
		return result;
	}
}
