package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.DrawTargetDTO;

//抽選対象のテーブルに対して操作を行うDAOクラス
public class DrawTargetDAO extends BaseDAO {

	//複数の入力情報を全てINSERTするメソッド
	public int insert(List<DrawTargetDTO> list) throws SQLException {
		int result = 0;
		//SQLの準備
		String sql = "INSERT INTO draw_targets(name,draw_id) values(?,?)";

		//DB接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {

			//受け取ったListから1件ずつDTOインスタンスを取り出し、順番にINSERT文を実行する
			for (DrawTargetDTO dto : list) {
				//DTOから名前とくじ引きIDを取り出し、SQLにセット
				ps.setString(1, dto.getName());
				ps.setInt(2, dto.getDrawId());
				//追加成功件数の合計を出す
				result += ps.executeUpdate();
			}
			//コミットを指示する
			tm.commit();
		}
		return result;
	}

	//指定されたくじ引きの抽選対象を全件取得し、DTOのListを返すメソッド
	public List<DrawTargetDTO> selectByDrawId(int drawId) throws SQLException {
		//取得したデータを持ったインスタンスたちを格納するList
		List<DrawTargetDTO> list = new ArrayList<>();
		//SQLの準備
		String sql = "SELECT id,name,draw_id FROM draw_targets WHERE draw_id = ? ORDER BY id";

		//DBに接続
		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, drawId);

			//SQLの実行
			try (ResultSet rs = ps.executeQuery()) {
				//取得した情報でDTOを作成し、Listに追加
				while (rs.next()) {
					DrawTargetDTO target = new DrawTargetDTO(rs.getInt("id"), rs.getString("name"),
							rs.getInt("draw_id"));
					list.add(target);
				}
			}
		}
		return list;
	}

	//受け取ったIDを元に、１件分の情報を取得し、DTOインスタンスを返すメソッド
	public DrawTargetDTO selectById(int targetId) throws SQLException {
		DrawTargetDTO dto = null;
		//SQLの準備
		String sql = "SELECT id,name,draw_id FROM draw_targets WHERE id = ?";

		//DBに接続
		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			//受け取ったIDをSQLにセット
			ps.setInt(1, targetId);
			//SQLの実行
			try (ResultSet rs = ps.executeQuery()) {
				//取得した情報をDTOに保存
				if (rs.next()) {
					dto = new DrawTargetDTO(rs.getInt("id"), rs.getString("name"), rs.getInt("draw_id"));
				}
			}
		}
		return dto;
	}

	//受け取ったtargetIdを元にDBから情報を削除するメソッド
	public int deleteByTargetId(int targetId) throws SQLException {
		int result;
		//SQLの準備
		String sql = "DELETE FROM draw_targets WHERE id = ?";
		//DB接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {
			//受け取ったIDをSQLにセット
			ps.setInt(1, targetId);
			//SQLの実行
			result = ps.executeUpdate();
			//コミットを指示する
			tm.commit();
		}
		return result;
	}

	//指定されたくじ引きの抽選対象者を全件削除するメソッド
	public int deleteAll(int drawId) throws SQLException {
		int result = 0;
		//SQLの準備
		String sql = "DELETE FROM draw_targets WHERE draw_id = ?";

		//DBに接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, drawId);
			//SQLの実行
			result = ps.executeUpdate();
			//コミットを指示する
			tm.commit();
		}
		return result;
	}
}
