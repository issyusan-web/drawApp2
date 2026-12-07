-- このschema.sqlはpsqlで実行することを前提に書かれています。

-- （必要なら）同名DBを先に削除
-- DROP DATABASE IF EXISTS drawapp;

-- ①DB作成
--ENCODING = 'UTF8'は「文字列データを UTF-8 として保存・解釈する」
--TEMPLATE = template0;は「まっさらな空のデータベースをテンプレートにして、新しいDBを作る」

CREATE DATABASE drawapp
    WITH
    ENCODING = 'UTF8'
    TEMPLATE = template0;
    
-- drawappのDBへ移動
\connect drawapp

-- ② 既存テーブルがあれば削除（外部キーもまとめて落とす）
DROP TABLE IF EXISTS draw_targets CASCADE;
DROP TABLE IF EXISTS draws CASCADE;
DROP TABLE IF EXISTS users  CASCADE;

-- ③ usersテーブル（ユーザー情報）
--   ・id              : 自動採番 PK
--   ・login_id        : ログインID（ユニーク）
--   ・password        : パスワード 
--   ・name            : 名前
--   ・auth            : 権限 0=一般 / 1=管理者（デフォルト0）

CREATE TABLE users (
    id        INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    login_id  VARCHAR(255) NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL,
    name      VARCHAR(255) NOT NULL,
    auth      INTEGER NOT NULL DEFAULT 0 CHECK (auth IN (0, 1))
);

-- ④ drawsテーブル（ユーザーが持つくじ引き情報）
--   ・id       :自動採番 PK
--   ・name     :くじ引き名
--   ・user_id :users.idへのFK

CREATE TABLE draws(
    id       INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name     VARCHAR(255) NOT NULL,
    user_id  INTEGER NOT NULL,
    CONSTRAINT fk_draws_users
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- ⑤ draw_targetsテーブル（くじに登録する対象）
--   ・id       : 自動採番 PK
--   ・name     : 対象名
--   ・draw_id : draws.id へのFK
--              親のくじ引き削除時に自動で一緒に削除（ON DELETE CASCADE）

CREATE TABLE draw_targets (
    id       INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name     VARCHAR(255) NOT NULL,
    draw_id  INTEGER NOT NULL,
    CONSTRAINT fk_draw_targets_draw
        FOREIGN KEY (draw_id)
        REFERENCES draws(id)
        ON DELETE CASCADE
);

