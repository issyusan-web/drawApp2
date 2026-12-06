package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.DrawDAO;
import domain.Draw;
import dto.DrawDTO;

//くじ引きに関する処理を行うServiceクラス
public class DrawService {

	//くじ引きを新規に作成するメソッド
	public int createDraw(Draw draw) throws SQLException {
		//DomainをDTOへ格納
		DrawDTO dto = new DrawDTO(draw.getName(), draw.getUserId());
		//DAOの呼び出し
		DrawDAO drawDAO = new DrawDAO();
		int drawId = drawDAO.insert(dto);
		return drawId;
	}

	//Drawテーブルから、受け取ったuserIdが持つ、くじ引きを全て取得するメソッド
	public List<Draw> getDrawsByUserId(int userId) throws SQLException {
		//DAOの呼び出し
		DrawDAO drawDAO = new DrawDAO();
		//全件取得、戻り値はインスタンスが入ったリスト
		List<DrawDTO> drawsList = drawDAO.selectByUserId(userId);
		//Domain用のリスト作成
		List<Draw> draws = new ArrayList<>();

		//取得したDTOをDomainに変換し、リストに格納する
		for (DrawDTO dto : drawsList) {
			draws.add(new Draw(dto.getId(), dto.getName(), dto.getUserId()));
		}
		return draws;
	}

	//指定されたくじ引きを削除するメソッド
	public int deleteDraw(int drawId) throws SQLException {
		DrawDAO dao = new DrawDAO();
		int result = dao.delete(drawId);
		return result;
	}

	//所有者チェックを行うメソッド
	public boolean isDrawOwnedByUser(int drawId, int userId)
			throws SQLException {
		DrawDAO dao = new DrawDAO();
		boolean result = dao.existsByIdAndUserId(drawId, userId);
		return result;
	}
}
