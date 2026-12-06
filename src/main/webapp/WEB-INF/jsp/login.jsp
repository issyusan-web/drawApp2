<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ログイン画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ユーザーログイン画面 --%>
<body>
	<h1 class="headline blue-design">ログイン</h1>
	<%-- IDやパスワードが間違っている場合はエラーメッセージを表示 --%>
	<c:if test="${loginError != null}">
		<div class="error">
			<p>
				<c:out value="${loginError}" />
			</p>
		</div>
	</c:if>

	<%-- ID・パスワードの入力フォーム --%>
	<form action="${pageContext.request.contextPath}/draw/login"
		method="post">
		<div class="center">
			<table border="1">
				<tr>
					<th>ユーザーID</th>
					<td><input type="text" name="loginId"></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><input type="password" name="password"></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<input type="submit" class="returnadmin blue-design" value="ログイン">
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/about">戻る</a>
	</p>
</body>

</html>