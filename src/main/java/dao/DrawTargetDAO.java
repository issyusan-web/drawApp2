package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import dto.DrawTargetDTO;

//抽選対象のテーブルに対して操作を行うDAOクラス
public class DrawTargetDAO extends BaseDAO{
	//複数の入力情報を全てINSERTするメソッド
	public int insert(List<DrawTargetDTO> list) throws SQLException{
		int result = 0;
		//SQLの準備
		String sql = "INSERT INTO draw_targets(name,draw_id) values(?,?)";

		//DB接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {

			//受け取ったListから１件ずつDTOインスタンスを取り出し、順番にINSERT文を実行するメソッド
			for (DrawTargetDTO dto : list) {
				//DTOからＩＤと名前を取り出し、SQLにセット
				ps.setString(1, dto.getName());
				ps.setInt(2, dto.getDrawId());
				//追加成功件数の合計を出す
				result += ps.executeUpdate();
			}
			//コミットする
			tm.commit();
		} 
		return result;
	}
}
