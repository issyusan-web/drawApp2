package action.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import action.Action;
import dto.UserDTO;
import service.UserService;

//ユーザー一覧を取得し、リクエストスコープに保存するクラス
public class UserListAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//全ユーザー取得
		UserService userService = new UserService();
		List<UserDTO> userList = userService.getAllUsers();
		request.setAttribute("userList", userList);
		return null;
	}

}
