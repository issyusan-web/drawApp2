<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>管理者用ユーザー情報編集確認画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 管理者用ユーザー情報編集確認画面 --%>
<body>
	<h1 class="headline blue-design">変更内容確認</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<h2 class="center">下記の内容でよろしければ、変更ボタンを押してください。</h2>
	<%-- 変更内容を表示し、確定した編集内容を送信するフォーム --%>
	<form
		action="${pageContext.request.contextPath}/draw/adminUserEditConfirm"
		method="post">
		<div class="center">
			<table border="1">
				<tr>
					<th>ログインID</th>
					<td><input type="hidden" name="userEditLoginId"
						value="<c:out value='${userEditLoginId}'/>"> <c:out
							value="${userEditLoginId}" /></td>
				</tr>
				<tr>
					<th>パスワード</th>
					<td><input type="hidden" name="userEditPassword"
						value="<c:out value='${userEditPassword}'/>"> <c:out
							value="${userEditPassword}" /></td>
				</tr>
				<tr>
					<th>お名前</th>
					<td><input type="hidden" name="userEditName"
						value="<c:out value='${userEditName}'/>"> <c:out
							value="${userEditName}" /></td>
				</tr>
			</table>
		</div>
		<p class="center">
			<%-- 編集対象のユーザーIDを送信 --%>
			<input type="hidden" name="editId" value="${editId}">
			<button type="submit" class="member-icon">変更する</button>
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>

</html>