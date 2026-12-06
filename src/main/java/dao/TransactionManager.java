package dao;

import java.sql.Connection;
import java.sql.SQLException;

//トランザクションを管理するクラス
public class TransactionManager implements AutoCloseable {
	private Connection conn;
	private boolean isCommit = false;

	//データベース接続情報を引数で受け取り、フィールドで保持して自動コミットを無効にするコンストラクタ
	public TransactionManager(Connection conn) throws SQLException {
		this.conn = conn;
		// 自動コミットモードをオフに設定(トランザクションの開始) 
		conn.setAutoCommit(false);
	}

	//トランザクション終了時にコミットを行うように設定するメソッド 
	public void commit() {
		this.isCommit = true;
	}

	//トランザクション終了時にロールバックを行うように設定するメソッド
	public void rollback() {
		isCommit = false;
	}

	//フラグに応じてコミットまたはロールバックを実行し、DB接続を閉じるメソッド 
	@Override
	public void close() throws SQLException {
		if (conn != null) {
			try {
				if (isCommit) {
					conn.commit();// コミットが指示されていればコミット 
				} else {
					conn.rollback();// そうでなければロールバック 
				}
			} finally {
				conn.close();// 接続を閉じる
			}
		}
	}
}
