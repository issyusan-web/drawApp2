<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>抽選対象全削除確認画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 抽選対象を全件削除していいか確認する画面 --%>
<body>
	<h1 class="headline blue-design">抽選対象全削除確認</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<h2 class="center">抽選対象を全件削除します。よろしいですか？</h2>
	<form action="${pageContext.request.contextPath}/draw/allDelete"
		method="post">
		<input type="hidden" name="drawId"
			value="<c:out value='${param.drawId}'/>">
		<p class="center">
			<button type="submit" class="member-icon delete-icon">削除</button>
		</p>
	</form>

	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>

</body>
</html>