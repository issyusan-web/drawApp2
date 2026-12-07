<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>管理ページ</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 管理画面 --%>
<body>
	<h1 class="headline blue-design">管理ページ</h1>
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

	<div class="member-container center">
		<c:forEach var="draw" items="${drawsList}">
			<form action="${pageContext.request.contextPath}/draw/play"
				method="get">
				<input type="hidden" name="drawId" value="${draw.id}">
				<button type="submit" class="member-icon">
					<c:out value="${draw.name}" />
				</button>
			</form>
		</c:forEach>
	</div>

	<hr>

	<p class="center">
		<a href="${pageContext.request.contextPath}/draw/targetRegister"><img
			src="${pageContext.request.contextPath}/img/TargetRegist.png"
			alt="抽選対象登録"></a> <a
			href="${pageContext.request.contextPath}/draw/target/delete"><img
			src="${pageContext.request.contextPath}/img/TargetDelete.png"
			alt="抽選対象削除"></a>
	</p>
	<%-- authの値が 0なら一般ユーザー、1なら管理者 --%>
	<c:choose>
		<c:when test="${user.auth == 0}">
			<p class="center">
				<a href="${pageContext.request.contextPath}/draw/myPage"><img
					src="${pageContext.request.contextPath}/img/information.png"
					alt="マイページ"></a>
			</p>
		</c:when>
		<c:otherwise>
			<p class="center">
				<a href="${pageContext.request.contextPath}/draw/userList"><img
					src="${pageContext.request.contextPath}/img/List.png" alt="一覧"></a>
			</p>
		</c:otherwise>
	</c:choose>

	<form action="${pageContext.request.contextPath}/draw/logout"
		method="post" style="text-align: right">
		<button type="submit" class="returnadmin blue-design">ログアウト</button>
	</form>
</body>
</html>