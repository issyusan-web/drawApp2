<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>くじ引き作成</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<!-- メンバー登録するJSP -->
<body>
	<h1 class="headline blue-design">くじ引き新規作成</h1>
	<p style="text-align: right">${user.name}様ログイン中</p>
	<c:if test="${not empty msg}">
		<div class="error">
			<h1>${msg}</h1>
		</div>
	</c:if>


	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>

</body>
</html>