<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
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
<a href="Main">メイン画面に戻る</a>
<br>
<div style="margin: 5px; background-color:#1760a0; color:white; padding-left: 10px;">
   <h2　style="margin: 0;">頂き物一覧</h2>
</div>
<c:choose>
  <c:when test="${empty todoItemList}">
   <p>頂き物の情報は記録されていません</p>
  </c:when>
  
  <c:otherwise>
    <c:forEach var="GiftItem" items="${giftItemList}">
      <div style="margin: 5px; border-bottom: 1px solid #ccc; padding-bottom: 5px;">
        <span style="margin-right: 15px;">
          ${GiftItem.when} : ${GiftItem.who} 
        </span>
        <form action="ViewGift" method="post" style="display:inline-block;">
          <input type="hidden" name="action" value="${GiftItem.fileName}">
          <button type="submit" style="background:blue; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">削除</button>
        </form>
      </div>
    </c:forEach>
  </c:otherwise>
</c:choose>
</body>
</html>