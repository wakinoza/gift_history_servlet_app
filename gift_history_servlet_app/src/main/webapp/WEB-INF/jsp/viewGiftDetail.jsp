<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<jsp:include page="header.jsp" />

<div style="margin: 5px; background-color:#1760a0; color:white; padding-left: 10px;">
   <h2　style="margin: 0;">頂き物の詳細</h2>
</div>
<div style="margin: 5px; border-bottom: 1px solid #ccc; padding-bottom: 5px;">
<p>いただいた日付：${currentGiftItem.when}</p>
<p>いただいた品物：${currentGiftItem.what}</p>
<p>贈り主：${currentGiftItem.who}</p>
<p>贈られた理由：${currentGiftItem.why}</p>
<p>おおよその値段：${currentGiftItem.howMuch}</p>
<p>返礼が必要か：${currentGiftItem.needReturn}</p>
<p>返礼をしたかどうか：${currentGiftItem.hasGaveReturn}</p>
</div>
<br>
<a href="Main">メイン画面に戻る</a>
</body>
</html>