<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>削除選択</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 抽選対象の選択削除・全削除・くじ引きの削除を選択する画面 --%>
<body>
	<h1 class="headline blue-design">削除選択ページ</h1>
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

		<%--くじ引き一覧の表示 --%>
		<table border="1">
			<tr>
				<th>くじ引き名</th>
				<th>対象選択削除</th>
				<th>対象全削除</th>
				<th>くじ引き削除</th>
			</tr>
			<%--スコープから値を取得 --%>
			<c:forEach var="draw" items="${drawsList}">
				<tr>
					<td>
						<%--くじ引き名表示 --%>
						<div class="member-icon">
							<c:out value="${draw.name}" />
						</div>
					</td>
					<td>
						<%--選択削除へ移動 --%>
						<form
							action="${pageContext.request.contextPath}/draw/target/selectDelete"
							method="get">
							<input type="hidden" name="drawId" value="${draw.id}">
							<button type="submit" class="member-icon delete-icon">
								削除</button>
						</form>
					</td>
					<td>
						<%--全削除へ移動 --%>
						<form action="${pageContext.request.contextPath}/draw/allDelete"
							method="get">
							<input type="hidden" name="drawId" value="${draw.id}">
							<button type="submit" class="member-icon delete-icon">
								削除</button>
						</form>
					</td>
					<td>
						<%--くじ引き削除へ移動 --%>
						<form action="${pageContext.request.contextPath}/draw/drawDelete"
							method="get">
							<input type="hidden" name="drawId" value="${draw.id}">
							<button type="submit" class="member-icon delete-icon">
								削除</button>
						</form>
					</td>
				</tr>
			</c:forEach>
		</table>
	</div>

	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>
</html>