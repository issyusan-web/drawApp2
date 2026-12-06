package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.DrawDTO;

//drawsテーブルに関するDB操作を行うDAOクラス
public class DrawDAO extends BaseDAO {

	//DBに情報を登録するメソッド
	public int insert(DrawDTO dto) throws SQLException {
		int drawId = 0;
		String sql = "INSERT INTO draws(name,user_id) VALUES(?,?) ";
		//DBに接続
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, dto.getName());
			ps.setInt(2, dto.getUserId());

			// DB への insert が成功した件数が int 型で返却される 
			int result = ps.executeUpdate();
			//insertが失敗した場合の処理
			if (result != 1) {
				throw new SQLException("くじ引きの登録に失敗しました。");
			}
			//登録した情報のIDを取得する
			try (ResultSet rs = ps.getGeneratedKeys()) {
				if (rs.next()) {
					drawId = rs.getInt("id");
					//取得に失敗したら
				} else {
					throw new SQLException("くじ引きIDの取得に失敗しました。");
				}
			}
			tm.commit();
		}
		return drawId;
	}

	//指定されたユーザーが所有するくじ引きを全件取得し、DTOのListを返すメソッド
	public List<DrawDTO> selectByUserId(int userId) throws SQLException {
		//取得したデータを持ったインスタンスたちを格納するList
		List<DrawDTO> list = new ArrayList<>();
		//SQLの準備
		String sql = "SELECT id,name,user_id FROM draws WHERE user_id = ? ORDER BY id";

		//DBに接続
		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, userId);

			//SQLの実行
			try (ResultSet rs = ps.executeQuery()) {
				//取得した情報でDTOを作成し、Listに追加
				while (rs.next()) {
					DrawDTO draw = new DrawDTO(rs.getInt("id"), rs.getString("name"), rs.getInt("user_id"));
					list.add(draw);
				}
			}
		}
		return list;
	}

	//指定されたくじ引きを削除し、削除件数を返すメソッド
	public int delete(int drawId) throws SQLException {
		int result = 0;
		String sql = "DELETE FROM draws WHERE id = ?";
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {
			ps.setInt(1, drawId);
			result = ps.executeUpdate();
			tm.commit();
		}
		return result;
	}

	//指定されたユーザーが所有するくじ引きか確認するメソッド
	public boolean existsByIdAndUserId(int drawId, int userId) throws SQLException {
		//SELECT 1 は、条件に一致するレコードが存在すれば、固定値の 1 を取得する書き方
		String sql = "SELECT 1 FROM draws WHERE id = ? AND user_id = ?";

		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			// 検索条件をセット
			ps.setInt(1, drawId);
			ps.setInt(2, userId);

			// SELECT文を実行
			try (ResultSet rs = ps.executeQuery()) {

				// 条件に一致するレコードが存在するかを返す
				if (rs.next()) {
					//存在すれば
					return true;
				} else {
					//存在しなければ
					return false;
				}
			}
		}
	}
}
