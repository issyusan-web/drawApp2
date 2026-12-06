<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ユーザー登録確認</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ユーザー登録確認画面 --%>
<body>
	<h1 class="headline blue-design">登録内容確認</h1>
	<h2 class="center">下記の内容でよろしければ、登録ボタンを押してください。</h2>
	<form action="${pageContext.request.contextPath}/draw/registerConfirm"
		method="post">

		<div class="center">
			<table border="1">
				<tr>
					<th>ユーザーID</th>
					<td><input type="hidden" name="loginId"
						value="<c:out value='${user.loginId}' />"> <c:out
							value="${user.loginId}" /></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><input type="hidden" name="password"
						value="<c:out value='${user.password}' />"> <c:out
							value="${user.password}" /></td>
				</tr>
				<tr>
					<th>お名前</th>
					<td><input type="hidden" name="name"
						value="<c:out value='${user.name}' />"> <c:out
							value="${user.name}" /></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<input type="submit" class="returnadmin blue-design" value="登録">
		</p>
		<p class="center">
			<a class="returnadmin blue-design"
				href="${pageContext.request.contextPath}/draw/register">戻る</a>
		</p>
	</form>
</body>
</html>