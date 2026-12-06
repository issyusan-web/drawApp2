<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>くじ引き削除確認</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- くじ引きを削除していいか確認する画面 --%>
<body>
	<h1 class="headline blue-design">くじ引き削除確認</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<h2 class="center">くじ引きと、それに紐づく抽選対象者をすべて削除します。よろしいですか？</h2>
	<form action="${pageContext.request.contextPath}/draw/drawDelete"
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