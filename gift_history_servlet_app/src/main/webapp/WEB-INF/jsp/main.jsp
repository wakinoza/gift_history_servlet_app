<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Recipe, java.util.List" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>頂き物記録アプリ</title>
</head>
<body>
<h1>頂き物記録アプリ</h1>
<p>
<c:out value="${loginUser.name}" />さん、ログイン中
<a href="Logout">ログアウトする</a>
</p>
<br>

<form action="NewGift">
  <button type="submit" style="background:blue; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">頂き物の新規記録</button>
</form>
<br>

<form action="ViewGifts">
  <button type="submit" style="background:blue; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">頂き物の一覧を見る</button>
</form>
<br>
</body>
</html>