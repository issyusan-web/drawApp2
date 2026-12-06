<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ユーザー情報編集確認画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ユーザー情報編集確認画面 --%>
<body>
	<h1 class="headline blue-design">変更内容確認</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<h2 class="center">下記の内容でよろしければ、変更ボタンを押してください。</h2>
	<form action="${pageContext.request.contextPath}/draw/editConfirm"
		method="post">
		<div class="container">
			<table border="1">
				<tr>
					<th>ユーザーID</th>
					<td><input type="hidden" name="editLoginId"
						value="<c:out value='${editLoginId}' />"> <c:out
							value="${editLoginId}" /></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><input type="hidden" name="editPassword"
						value="<c:out value='${editPassword}' />"> <c:out
							value="${editPassword}" /></td>
				</tr>
				<tr>
					<th>お名前</th>
					<td><input type="hidden" name="editName"
						value="<c:out value='${editName}' />"> <c:out
							value="${editName}" /></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<input type="submit" class="returnadmin blue-design" value="変更する">
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/myPage">マイページに戻る</a>
	</p>
</body>

</html>