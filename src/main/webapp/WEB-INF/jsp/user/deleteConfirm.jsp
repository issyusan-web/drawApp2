<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ユーザー情報削除確認画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ユーザー情報の削除確認画面 --%>
<body>
	<h1 class="headline blue-design">ユーザー情報削除確認画面</h1>
	<p style="text-align: right"><c:out value="${user.name}" />様ログイン中</p>
	
	<h2 class="center">下記の内容でよろしければ、退会ボタンを押してください。</h2>
	<%-- 削除失敗時のエラーメッセージ表示 --%>
	<c:if test="${not empty deleteError}">
		<div class="error">
			<p><c:out value="${deleteError}" /></p>
		</div>
	</c:if>
	<h2 class="center">ユーザー情報</h2>
	<form action="${pageContext.request.contextPath}/draw/delete" method="post">
		<div class="center">
			<table border="1">
				<tr>
					<th>ユーザーID</th>
					<td><c:out value="${user.loginId}" /></td>
				</tr>
				<tr>
					<th>お名前</th>
					<td><c:out value="${user.name}" /></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><input type="password" class="passwordField"
						value="<c:out value='${user.password}' />" readonly>
						<button type="button" onclick="togglePassword()">表示</button></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<input type="submit" class="returnadmin blue-design" value="退会する">
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/myPage">マイページに戻る</a>
	</p>

	<script src="${pageContext.request.contextPath}/js/pass.js"></script>

</body>

</html>