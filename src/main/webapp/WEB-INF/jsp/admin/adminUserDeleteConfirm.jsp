<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>管理者用ユーザー情報削除確認画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 管理者用ユーザー情報削除確認画面 --%>
<body>
	<h1 class="headline blue-design">ユーザー情報削除確認画面</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<h2 class="center">下記の内容でよろしければ、削除ボタンを押してください。</h2>
	<%-- 削除失敗時のエラーメッセージ表示 --%>
	<c:if test="${not empty deleteError}">
		<div style="color: red;">
			<p>
				<c:out value="${deleteError}" />
			</p>
		</div>
	</c:if>
	<%-- 削除対象のユーザー情報を表示し、削除リクエストを送信するフォーム --%>
	<form
		action="${pageContext.request.contextPath}/draw/adminUserDeleteConfirm"
		method="post">
		<div class="center">
			<table border="1">
				<tr>
					<th>ユーザーID</th>
					<td><c:out value="${targetUser.loginId}" /></td>
				</tr>
				<tr>
					<th>お名前</th>
					<td><c:out value="${targetUser.name}" /></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><c:out value="${targetUser.password}" /></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<%-- 削除対象のユーザーIDを送信 --%>
			<input type="hidden" name="userId" value="${targetUser.id}">
			<button type="submit" class="member-icon delete-icon">削除</button>
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>

</html>