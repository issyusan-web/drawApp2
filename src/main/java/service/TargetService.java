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
}
