import org.mindrot.jbcrypt.BCrypt;

//管理者情報をDBに初期登録するために、パスワードをハッシュ化するためのクラス
public class PasswordGenerator {
	public static void main(String[] args) {
		String password = "adpass";

		String hash = BCrypt.hashpw(password, BCrypt.gensalt(12));

		System.out.println(hash);
	}
}
