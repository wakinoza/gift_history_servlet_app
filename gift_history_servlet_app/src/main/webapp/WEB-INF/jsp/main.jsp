<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<jsp:include page="header.jsp" />

<form action="NewGift">
  <button type="submit" style="background:orange; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">頂き物の新規記録</button>
</form>
<br>

<div style="margin: 5px; background-color:#1760a0; color:white; padding-left: 10px;">
   <h2　style="margin: 0;">頂き物一覧</h2>
</div>
<c:choose>
  <c:when test="${empty todoItemList}">
   <p>頂き物の記録はありません</p>
  </c:when>
  
  <c:otherwise>
    <c:forEach var="GiftItem" items="${giftItemList}">
      <div style="margin: 5px; border-bottom: 1px solid #ccc; padding-bottom: 5px;">
        <span style="margin-right: 15px;">
         <p>日付： ${GiftItem.when} 、 誰から：${GiftItem.who} <p>
        </span>
        <form action="Main" method="post" style="display:inline-block;">
          <input type="hidden" name="checketails" value="${todoItem.fileName}">
          <button type="submit" style="background:blue; border:none; border-radius:5px; color:white; cursor:pointer; padding:5px;">詳細確認</button>
        </form>
      </div>
    </c:forEach>
  </c:otherwise>
</c:choose>
</body>
</html>