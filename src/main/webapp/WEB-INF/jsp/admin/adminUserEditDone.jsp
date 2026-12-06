<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>管理者用ユーザー情報編集完了画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 管理者用ユーザー情報編集完了画面 --%>
<body>
	<h1 class="headline blue-design">変更完了</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<h2 class="center">
		<c:out value="${targetName}" />
		さんの登録内容の変更が完了しました
	</h2>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>
</html>