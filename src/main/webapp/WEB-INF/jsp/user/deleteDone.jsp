<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">

<title>ユーザー情報削除完了画面</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ユーザー情報削除完了画面 --%>
<body>
	<h1 class="headline blue-design">ユーザー情報削除完了</h1>
	<h2 class="center">ユーザー情報の削除が完了しました</h2>
	<div class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/about">トップ画面に戻る</a>
	</div>
</body>

</html>