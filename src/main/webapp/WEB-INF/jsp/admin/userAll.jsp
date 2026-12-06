<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ユーザー情報一覧</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 管理者がユーザー情報の一覧表示・編集・削除を行う画面 --%>
<body>
	<h1 class="headline blue-design">ユーザー情報一覧</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<%-- 汎用エラーメッセージ表示（不正なリクエストなど） --%>
	<c:if test="${not empty errorMsg}">
		<div class="error">
			<p>
				<c:out value="${errorMsg}" />
			</p>
		</div>
	</c:if>

	<%-- 削除失敗時のエラーメッセージ表示 --%>
	<c:if test="${not empty deleteError}">
		<div class="error">
			<p>
				<c:out value="${deleteError}" />
			</p>
		</div>
	</c:if>
	<div class="center">
		<table border=1>
			<tr>
				<th>ID</th>
				<th>ログインID</th>
				<th>パスワード</th>
				<th>名前</th>
				<th>権限</th>
				<th>ユーザー編集</th>
				<th>ユーザー削除</th>
			</tr>
			<%-- ユーザー一覧を表示 --%>
			<c:forEach var="u" items="${userList}">
				<tr>
					<td>${u.id}</td>
					<td><c:out value="${u.loginId}" /></td>
					<%-- パスワードの表示・非表示を切り替える --%>
					<td><input type="password" class="passwordField"
						value="<c:out value='${u.password}' />" readonly>
						<button type="button" onclick="togglePassword(this)">表示</button></td>
					<td><c:out value="${u.name}" /></td>
					<td>${u.auth}</td>

					<td>
						<%-- 管理者ユーザーは編集不可とし、一般ユーザーのみ編集ボタンを表示 --%> <c:choose>
							<c:when test="${u.auth == 1}">編集不可</c:when>
							<c:otherwise>
								<%-- 選択したユーザーのIDを送信し、編集画面へ遷移 --%>
								<form
									action="${pageContext.request.contextPath}/draw/adminUserEdit"
									method="get">
									<input type="hidden" name="userId" value="${u.id}">
									<button type="submit" class="member-icon">編集</button>
								</form>
							</c:otherwise>
						</c:choose>
					</td>

					<td>
						<%-- 管理者ユーザーは削除不可とし、一般ユーザーのみ削除ボタンを表示 --%> <c:choose>
							<c:when test="${u.auth == 1}">削除不可</c:when>
							<c:otherwise>
								<%-- 選択したユーザーのIDを送信し、削除確認画面へ遷移 --%>
								<form
									action="${pageContext.request.contextPath}/draw/adminUserDelete"
									method="get">
									<input type="hidden" name="userId" value="${u.id}">
									<button type="submit" class="member-icon delete-icon">削除</button>
								</form>
							</c:otherwise>
						</c:choose>
					</td>
				</tr>
			</c:forEach>
		</table>
	</div>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>

	<script src="${pageContext.request.contextPath}/js/pass.js"></script>
</body>
</html>