<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>登録結果</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<!-- 抽選対象者の登録完了JSP -->
<body>
	<p style="text-align: right">${user.name}様ログイン中</p>
	<div class="center">
		<c:if test="${not empty msg}">
			<div class="success">
				<h1>${msg}</h1>
			</div>
		</c:if>
	</div>

	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>
</html>