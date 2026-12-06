<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>抽選対象削除確認画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 削除する抽選対象を表示し、最終確認を行う画面 --%>
<body>
	<h1 class="headline blue-design">削除確認</h1>
	<h2 class="center">以下の抽選対象を削除します。いいですか？</h2>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>
	<div class="center">
		<table border="1">
			<tr style="font-size: 25px;">
				<th>名前</th>
				<td><c:out value="${target.name}" /></td>
			</tr>
		</table>
	</div>

	<form
		action="${pageContext.request.contextPath}/draw/targetSelectDeleteConfirm"
		method="post">
		<p class="center">
			<input type="hidden" name="targetId" value="${target.id}">
			<button type="submit" class="member-icon delete-icon">削除</button>
		</p>
	</form>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>
</html>