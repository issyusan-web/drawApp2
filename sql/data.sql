-- 管理者ユーザーの登録

-- 現在の仕様での管理者ユーザーの登録は以下
INSERT INTO users (login_id, password, name, auth)
VALUES ('admin', 'adpass', '管理者', 1);

-- パスワードをハッシュ化する場合は、事前にPasswordGenerator.javaでハッシュ化してパスワードの値にする必要がある
-- INSERT INTO users (login_id, password_hash, name, auth)
-- VALUES ('admin', 'ここにはハッシュ化した値を入れる', '管理者', 1);