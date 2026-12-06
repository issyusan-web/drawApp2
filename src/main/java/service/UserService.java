package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.UserDAO;
import domain.User;
import dto.UserDTO;

//ユーザーに関するserviceクラス
public class UserService {

	//新規ユーザー登録を実行するメソッド
	public boolean registerUser(User user) throws SQLException {
		//受け取ったドメインをDTOへ保存
		UserDTO dto = new UserDTO(user.getLoginId(), user.getPassword(), user.getName());
		UserDAO userDAO = new UserDAO();
		//DBへの登録を行う
		int result = userDAO.insert(dto);
		//実行結果によって返す値を変える
		return result == 1;
	}

	//全ユーザーの情報を取得するメソッド
	public List<User> getAllUsers() throws SQLException {
		UserDAO dao = new UserDAO();
		List<UserDTO> dtoList = dao.selectAll();
		List<User> userList = new ArrayList<>();

		//DTOからDomainへ変換
		for (UserDTO dto : dtoList) {
			User user = new User(dto.getId(), dto.getLoginId(),
					dto.getPassword(), dto.getName());
			user.setAuth(dto.getAuth());
			userList.add(user);
		}
		return userList;
	}

	//指定されたIDを元にユーザー情報を取得するメソッド
	public User findById(int id) throws SQLException {
		UserDAO dao = new UserDAO();
		UserDTO dto = dao.selectById(id);
		//対象ユーザーが存在しない場合
		if (dto == null) {
			return null;
		}
		//DTOからDomainへ変換
		User user = new User(dto.getId(), dto.getLoginId(),
				dto.getPassword(), dto.getName());
		user.setAuth(dto.getAuth());
		return user;
	}

	//ユーザー情報を変更するメソッド
	public boolean updateUser(User user) throws SQLException {
		//受け取ったドメインをDTOへ保存
		UserDTO dto = new UserDTO(user.getId(), user.getLoginId(), user.getPassword(), user.getName(), user.getAuth());
		UserDAO userDAO = new UserDAO();
		//DBの情報を更新する
		int result = userDAO.update(dto);
		//実行結果によって返す値を変える
		return result == 1;
	}

	//ユーザー情報を削除するメソッド
	public boolean deleteUser(int id) throws SQLException {
		// 削除したいユーザーIDをDAOに渡す
		UserDAO userDAO = new UserDAO();
		//DBの情報を削除する
		int result = userDAO.delete(id);
		//実行結果によって返す値を変える
		return result == 1;
	}

	//ログインIDとパスワードを確認し、ユーザー認証を行うメソッド
	public User authenticate(String loginId, String password) throws SQLException {
		UserDAO userDAO = new UserDAO();
		// Action から受け取ったパラメーターを DAO のメソッドへ渡す
		UserDTO userDTO = userDAO.selectByLoginId(loginId);

		//DAOでのselect成功時はUserDTOに該当するユーザー情報が格納されている
		// ユーザーが入力した値と DB の値が等しいかチェック
		if (userDTO != null && userDTO.getPassword().equals(password)) {
			// 等しい場合は DTO の情報を user Domain に格納
			User user = new User(userDTO.getLoginId(), userDTO.getPassword(), userDTO.getName());
			user.setId(userDTO.getId());
			user.setAuth(userDTO.getAuth());
			//user Domainを返す
			return user;
		}
		//ユーザーが存在しない、またはパスワードが一致しない場合はnullを返す
		return null;
	}

	//新規ユーザー登録時のログインID重複チェックを行うメソッド
	public boolean isLoginIdAvailable(String loginId) throws SQLException {
		UserDAO userDAO = new UserDAO();
		UserDTO userDTO = userDAO.selectByLoginId(loginId);

		//ログインIDが使用されていなければtrueを返す
		return userDTO == null;
	}

	//ユーザー情報変更時のログインID重複チェックを行うメソッド
	public boolean isLoginIdAvailableForUpdate(int id, String loginId) throws SQLException {
		UserDAO userDAO = new UserDAO();
		UserDTO userDTO = userDAO.selectByLoginId(loginId);

		// 入力されたログインIDが使われていない場合
		if (userDTO == null) {
			return true;
		}
		// 入力されたログインIDが自分自身のものである場合
		if (userDTO.getId() == id) {
			return true;
		}
		// 入力されたログインIDが他のユーザーに使われている場合
		return false;
	}

}
