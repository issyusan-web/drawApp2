package action;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//各Actionクラスの共通処理を定義するインターフェース
public interface Action {

	//リクエストに応じた処理を実行し、遷移先のパスを返すメソッド
	String execute(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, SQLException;
}
