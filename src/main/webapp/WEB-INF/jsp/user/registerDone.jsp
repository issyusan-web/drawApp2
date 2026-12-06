<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ユーザー登録完了</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ユーザー登録完了画面 --%>
<body>
	<h1 class="headline blue-design">ユーザー登録完了</h1>
	<h2 class="center">ユーザー登録が完了しました</h2>
	<p class="center">
		<a class="returnadmin blue-design" href="${pageContext.request.contextPath}/draw/login">ログイン画面へ</a>
	</p>
</body>
</html>