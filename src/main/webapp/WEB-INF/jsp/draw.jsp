<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>DRAW APP</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- ホーム画面 --%>
<body>
	<%-- 抽選対象の情報が取得できなかった場合はエラーメッセージを表示 --%>
	<c:if test="${not empty errorMSG}">
		<div class="error">
			<h1>
				<c:out value="${errorMSG}" />
			</h1>
		</div>
	</c:if>

	<h2>～己の順番を待ちわびし者達～</h2>
	<%-- 抽選待ちの対象者を表示 --%>
	<div class="member-container">
		<c:forEach var="target" items="${targetsList}">
			<div class="member-icon">
				<c:out value="${target.name}" />
				さん
			</div>
		</c:forEach>
	</div>

	<hr>

	<%-- 抽選で選ばれた対象者を表示 --%>
	<div>
		<c:choose>
			<c:when test="${not empty choiceTarget}">
				<div class="choice-center">
					<div class="member-choice">
						<c:out value="${choiceTarget.name}" />
						さん
					</div>
				</div>
			</c:when>
			<c:otherwise>
				<c:if test="${not empty choiceError}">
					<div class="center" style="color: red;">
						<h1>
							<c:out value="${choiceError}" />
						</h1>
					</div>
				</c:if>
			</c:otherwise>
		</c:choose>
	</div>

	<div class="center">
		<%-- 抽選処理 --%>
		<form action="${pageContext.request.contextPath}/draw/random"
			method="post">
			<input type="image"
				src="${pageContext.request.contextPath}/img/Choice.png" alt="抽選する">
		</form>

		<%-- リセット処理 --%>
		<form action="${pageContext.request.contextPath}/draw/play"
			method="get">
			<input type="hidden" name="drawId" value="${sessionScope.drawId}">
			<input type="image"
				src="${pageContext.request.contextPath}/img/Reset.png" alt="リセット">
		</form>
	</div>

	<p class="center">✨管理ページで「己の順番を待ちわびし者達」に追加、削除ができるよ✨</p>
	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>

	<hr>

	<%-- 抽選が終わった対象者を表示 --%>
	<h2>～終わって解放されし者達～</h2>
	<div class="finished-area">
		<c:if test="${not empty finishedTargetList}">
			<c:forEach var="end" items="${finishedTargetList}">
				<div class="finished-mover">
					<c:out value="${end.name}" />
					さん
				</div>
			</c:forEach>
		</c:if>
	</div>


	<%-- クラッカー用 --%>
	<c:if test="${not empty choiceTarget}">
		<script src="${pageContext.request.contextPath}/js/confetti.js"></script>
	</c:if>

	<%-- 終了者バウンド移動用 --%>
	<script src="${pageContext.request.contextPath}/js/mover.js"></script>


</body>
</html>