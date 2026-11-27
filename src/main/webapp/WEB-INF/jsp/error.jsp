<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>エラー</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>
<body>

    <h1 class="headline blue-design">エラー</h1>

    <div class="error center">
        <h1>${msg}</h1>
    </div>

    <p class="center">
        時間をおいて、再度お試しください。
    </p>

    <p class="center">
        <c:choose>
            <c:when test="${not empty user}">
                <a class="returnadmin blue-design"
                    href="${pageContext.request.contextPath}/draw/admin">
                    管理ページに戻る
                </a>
            </c:when>
            <c:otherwise>
                <a class="returnadmin blue-design"
                    href="${pageContext.request.contextPath}/draw/about">
                    トップページに戻る
                </a>
            </c:otherwise>
        </c:choose>
    </p>

</body>
</html>