package action.admin;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import action.Action;
import dto.UserDTO;
import service.UserService;

public class AdminUserEditAction implements Action {
	@Override
	public String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException {
		request.setCharacterEncoding("UTF-8");

		//任意のユーザーのIDを取得
		String userIdStr = request.getParameter("userId");
		if (userIdStr == null || !userIdStr.matches("\\d+")) {
			request.setAttribute("errorMsg", "不正なリクエストです。");
			return "/userList";
		}
		int userId=0;
		try {
			userId = Integer.parseInt(userIdStr);
		}catch (NumberFormatException e) {
			request.setAttribute("errorMsg", "指定されたユーザーは利用できません。");
			return "/userList";
		}

		// DBから対象ユーザー情報を取得
		UserService userService = new UserService();
		UserDTO dto = userService.findById(userId);

		if (dto == null) {
			request.setAttribute("errorMsg", "ユーザー情報が取得できませんでした。");
			return "/userList";
		}
		
		request.setAttribute("targetUser", dto);
		return "/admin/adminUserEdit";
	}

}
