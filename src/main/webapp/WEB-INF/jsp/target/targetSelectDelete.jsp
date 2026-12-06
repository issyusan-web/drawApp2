<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>抽選対象削除</title>
<%@ include file="/WEB-INF/jsp/common/header.jsp"%>
</head>

<%-- 削除する抽選対象を選択する画面 --%>
<body>
	<h1 class="headline blue-design">対象選択削除</h1>
	<p style="text-align: right">
		<c:out value="${user.name}" />
		様ログイン中
	</p>

	<%-- 削除対象者の選択を促すメッセージを中央に表示 --%>
	<h2 class="center">どの抽選対象を削除しますか？</h2>

	<%-- selectErrorに値が入っている場合 --%>
	<c:if test="${not empty selectError}">
		<div class="error">
			<p>
				<c:out value="${selectError}" />
			</p>
		</div>
	</c:if>

	<%-- deleteErrorに値が入っている場合 --%>
	<c:if test="${not empty deleteError}">
		<div class="error">
			<p>
				<c:out value="${deleteError}" />
			</p>
		</div>
	</c:if>

	<%-- 抽選対象の有無によって表示内容を切り替える --%>
	<c:choose>
		<%-- targetsListに抽選対象が1件以上存在する場合 --%>
		<c:when test="${not empty targetsList}">
			<div class="container">
				<%-- 抽選対象一覧から1件ずつ取り出して表示する --%>
				<c:forEach var="target" items="${targetsList}">
					<div class="member-box">
						<p>
							名前：
							<c:out value="${target.name}" />
						</p>
						<form
							action="${pageContext.request.contextPath}/draw/target/targetSelectDeleteConfirm"
							method="get">
							<%-- 削除対象のIDを非表示の入力欄に格納 --%>
							<input type="hidden" name="targetId" value="${target.id}">
							<%-- フォームを送信するための削除ボタン --%>
							<button type="submit" class="member-icon delete-icon">
								削除</button>
						</form>
					</div>
				</c:forEach>
			</div>
		</c:when>

		<%-- targetsListが空、または存在しない場合 --%>
		<c:otherwise>
			<p class="center error">削除できる抽選対象がありません。</p>
		</c:otherwise>
	</c:choose>

	<p class="center">
		<a class="returnadmin blue-design"
			href="${pageContext.request.contextPath}/draw/admin">管理ページに戻る</a>
	</p>
</body>
</html>