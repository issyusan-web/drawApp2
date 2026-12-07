<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%-- アプリケーションへの初回アクセス時に案内ページへ遷移するJSP --%>
<%
//FrontControllerの案内ページ表示処理へフォワードする
request.getRequestDispatcher("/draw/about").forward(request, response);
%>
