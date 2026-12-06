<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ユーザー情報編集画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 管理者用ユーザー情報編集画面 --%>
<body>
	<h1 class="headline blue-design">ユーザー情報編集画面</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<%-- 入力値チェック時のエラーメッセージ表示 --%>
	<c:if test="${not empty errorMsg}">
		<ul>
			<c:forEach var="msg" items="${errorMsg}">
				<li style="color: red;"><c:out value="${msg}" /></li>
			</c:forEach>
		</ul>
	</c:if>

	<%-- 更新失敗時のエラーメッセージ表示 --%>
	<c:if test="${not empty editError}">
		<div style="color: red;">
			<p>
				<c:out value="${editError}" />
			</p>
		</div>
	</c:if>
	<h2 class="center">変更内容入力</h2>
	<%-- 編集対象のユーザー情報を表示し、変更内容を送信するフォーム --%>
	<form action="${pageContext.request.contextPath}/draw/adminUserEdit"
		method="post">
		<div class="center">
			<table border="1">
				<tr>
					<th>ログインID</th>
					<td><input type="text" name="editLoginId"
						value="<c:out value='${targetUser.loginId}'/>"></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><input type="text" name="editPassword"
						value="<c:out value='${targetUser.password}'/>"></td>
				</tr>
				<tr>
					<th>お名前</th>
					<td><input type="text" name="editName"
						value="<c:out value='${targetUser.name}'/>"></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<%-- 編集対象のユーザーIDを送信 --%>
			<input type="hidden" name="editId" value="${targetUser.id}">
			<input type="submit" class="returnadmin blue-design"
				value="変更する（確認画面へ）">
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>
</html>