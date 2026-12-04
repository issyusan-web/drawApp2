package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.UserDTO;

//usersテーブルに対するDB操作を行うDAO
public class UserDAO extends BaseDAO {

	//受け取ったloginIdを元にDBからユーザー情報を取得するメソッド。
	public UserDTO selectByLoginId(String loginId) throws SQLException {
		UserDTO dto = null;
		String sql = "SELECT id,login_id,password,name,auth FROM users WHERE login_id = ?";

		//DBに接続、SQL文の準備
		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);) {
			// 引数で受け取った変数 loginId で検索
			ps.setString(1, loginId);

			//SQLの実行
			try (ResultSet rs = ps.executeQuery()) {

				// 検索にヒットしたデータがあれば DTO に格納
				if (rs.next()) {
					dto = new UserDTO();
					dto.setId(rs.getInt("id"));
					dto.setLoginId(rs.getString("login_id"));
					dto.setPassword(rs.getString("password"));
					dto.setName(rs.getString("name"));
					dto.setAuth(rs.getInt("auth"));
				}
			}
		}
		return dto;
	}

	//新規ユーザー情報をDBに登録するメソッド
	public int insert(UserDTO dto) throws SQLException {
		int result = 0;
		String sql = "INSERT INTO users(login_id, password, name) VALUES(?, ?, ?)";

		// DBへ接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {

			ps.setString(1, dto.getLoginId());
			ps.setString(2, dto.getPassword());
			ps.setString(3, dto.getName());

			// DB への insert が成功した件数が int 型で返却される 
			result = ps.executeUpdate();
			tm.commit();
		}
		return result;
	}

	//既存のユーザー情報を更新するメソッド
	public int update(UserDTO dto) throws SQLException {
		int result = 0;
		String sql = "UPDATE users SET password = ?, name = ?,login_id = ? WHERE id = ?";

		// DBへ接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {

			ps.setString(1, dto.getPassword());
			ps.setString(2, dto.getName());
			ps.setString(3, dto.getLoginId());
			ps.setInt(4, dto.getId());

			// DB への update が成功した件数が int 型で返却される 
			result = ps.executeUpdate();
			tm.commit();
		}
		return result;
	}

	//IDを元にユーザー情報を削除するメソッド
	public int delete(int id) throws SQLException {
		int result = 0;
		String sql = "DELETE FROM users WHERE id = ?";

		// DBへ接続、トランザクション開始
		try (Connection conn = getConnection();
				TransactionManager tm = new TransactionManager(conn);
				PreparedStatement ps = conn.prepareStatement(sql);) {

			ps.setInt(1, id);

			// DBへのdeleteが成功した件数がint型で返却される
			result = ps.executeUpdate();
			tm.commit();
		}
		return result;
	}

	//全てのユーザー情報を取得するメソッド
	public List<UserDTO> selectAll() throws SQLException {
		List<UserDTO> userList = new ArrayList<>();
		String sql = "SELECT id,login_id,password,name,auth FROM users ORDER BY id";

		//DBに接続、SQL文の準備・実行
		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();) {

			//取得したユーザー情報をDTOに格納し、リストに追加
			while (rs.next()) {
				UserDTO dto = new UserDTO();
				dto.setId(rs.getInt("id"));
				dto.setLoginId(rs.getString("login_id"));
				dto.setPassword(rs.getString("password"));
				dto.setName(rs.getString("name"));
				dto.setAuth(rs.getInt("auth"));
				userList.add(dto);
			}
		}
		return userList;
	}

	//IDを元に１人分のユーザー情報を取得するメソッド
	public UserDTO selectById(int id) throws SQLException {
		UserDTO dto = null;
		String sql = "SELECT id,login_id,password,name,auth FROM users WHERE id = ?";
		
		//DBに接続、SQL文の準備
		try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);) {
			ps.setInt(1, id);

			//SQLの実行
			try (ResultSet rs = ps.executeQuery();) {
				//対象ユーザーが存在する場合はDTOに格納
				if (rs.next()) {
					dto = new UserDTO();
					dto.setId(rs.getInt("id"));
					dto.setLoginId(rs.getString("login_id"));
					dto.setPassword(rs.getString("password"));
					dto.setName(rs.getString("name"));
					dto.setAuth(rs.getInt("auth"));
				}
			}
		}
		return dto;
	}
}