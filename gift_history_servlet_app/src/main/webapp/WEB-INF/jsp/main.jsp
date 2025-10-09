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
 <div style="margin: 5px; background-color:#1760a0; color:white; padding-left: 10px;">
   <h2　style="margin: 0;">お返しが必要な頂き物一覧</h2>
 </div>
 <c:choose>
  <c:when test="${empty todoItemList}">
   <p>お返しが必要な頂き物はありません</p>
  </c:when>
  
  <c:otherwise>
    <c:forEach var="GiftItem" items="${giftItemList}">
      <div style="margin: 5px; border-bottom: 1px solid #ccc; padding-bottom: 5px;">
        <span style="margin-right: 15px;">
          ${GiftItem.when} : ${GiftItem.who} 
        </span>
        <form action="NewGift" method="post" style="display:inline-block;">
          <input type="hidden" name="action" value="${todoItem.fileName}">
          <button type="submit" style="background:blue; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">記録を確認・変更</button>
        </form>
      </div>
    </c:forEach>
  </c:otherwise>
</c:choose>

<form action="ViewGifts">
  <button type="submit" style="background:blue; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">頂き物の一覧を見る</button>
</form>
<br>
</body>
</html>