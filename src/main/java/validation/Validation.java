package validation;

import java.util.ArrayList;
import java.util.List;

//入力値の検証とエラーメッセージの管理を行うクラス
public class Validation {

	// エラーメッセージを保持する String 型の errorMsgList という名前のリスト 
	private List<String> errorMsgList;

	// コンストラクタ。new したときに メンバ変数のリストを初期化
	public Validation() {
		this.errorMsgList = new ArrayList<>();
	}

	//null、空文字、空白文字のみの場合はエラーメッセージを追加するメソッド
	public List<String> isBlank(List<String> list) {
		List<String> newList = new ArrayList<String>();
		for (String s : list) {
			//有効な要素を新しいリストに追加
			if (s != null && !s.trim().isEmpty()) {
				newList.add(s);
			}
		}
		return newList;
	}

	//null、空文字、空白文字のみの場合はエラーメッセージを追加
	public void isBlank(String textName, String text) {
		if (text == null || text.isBlank()) {
			this.errorMsgList.add(textName + "が入力されていません");
		}
	}

	//テキストの長さが指定範囲内かをチェックし、nullまたは範囲外の場合はエラーメッセージを追加するメソッド
	public void length(String textName, String text, int min, int max) {
		if (text == null || text.length() < min || text.length() > max) {
			this.errorMsgList.add(textName + "は、" + min + "文字以上、" + max + "文字以下で入力してください");
		}
	}

	//テキストの長さが最大値以下かをチェックし、nullまたは最大値を超えている場合はエラーメッセージを追加するメソッド
	public void length(String textName, String text, int max) {
		if (text == null || text.length() > max) {
			this.errorMsgList.add(textName + "は、" + max + "文字以内で入力してください");
		}
	}

	// エラーメッセージが 1 つでも存在するかどうかをチェックするメソッド 
	public boolean hasErrorMsg() {
		return !errorMsgList.isEmpty();
	}

	//エラーメッセージをリストに追加するメソッド
	public void addErrorMsg(String msg) {
		errorMsgList.add(msg);
	}

	//保持しているエラーメッセージのリストを返すメソッド
	public List<String> getErrorMsgList() {
		return errorMsgList;
	}

}