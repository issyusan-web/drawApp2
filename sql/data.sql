-- 管理者ユーザーの登録
-- パスワードはハッシュ化するため、事前にPasswordGenerator.javaでハッシュ化する必要がある。

INSERT INTO users (login_id, password_hash, name, auth)
VALUES ('admin', '$2a$12$2SqYF2tLBIzNZ5c681nE.uX4nrxmi3Z4pvKR7rrF/pZBSjWWYKZlq', '管理者', 1);


INSERT INTO users (login_id, password, name, auth)
VALUES ('admin', 'adpass', '管理者', 1);