<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>抽選対象登録</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 抽選対象登録画面 --%>
<body>
	<h1 class="headline blue-design">抽選対象登録</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<c:if test="${not empty msg}">
		<div class="error">
			<h1>
				<c:out value="${msg}" />
			</h1>
		</div>
	</c:if>

	<form action="${pageContext.request.contextPath}/draw/targetRegister"
		method="post">

		<h2 class="center">既存のくじ引きに追加する場合は以下から選択</h2>
		<div class="container">
			<select name="drawId">
				<c:forEach var="draw" items="${drawsList}">
					<option value="${draw.id}"><c:out value="${draw.name}" /></option>
				</c:forEach>
			</select>
		</div>

		<h2 class="center">新規にくじ引きを作成する場合は以下にくじ引き名を入力</h2>
		<div class="center">
			<input type="text" name="drawName">
		</div>

		<hr>

		<div class="container">
			<c:forEach var="i" begin="1" end="25" step="1">
				<div class="member-box">
					<p>${i}人目</p>
					<input type="text" name="name">
				</div>
			</c:forEach>
		</div>
		<p class="center">
			<input type="submit" class="returnadmin blue-design" value="登録">
		</p>
	</form>

	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>

</body>
</html>