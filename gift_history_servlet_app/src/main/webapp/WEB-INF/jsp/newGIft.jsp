<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import=java.util.List" %>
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
<h2>記録したい頂き物の情報を入力してください</h2>
 <form action="NewGift" method= "post">
   いただいた品物　：　  <input type="text" name="what">
   いただいた月　 
   <select name="month">
     <option value="m1">1</option>
     <option value="m2">2</option>
     <option value="m3">3</option>
     <option value="m4">4</option>
     <option value="m5">5</option>
     <option value="m6">6</option>
     <option value="m7">7</option>
     <option value="m8">8</option>
     <option value="m9">9</option>
     <option value="m10">10</option
     <option value="m11">11</option>
     <option value="m12">12</option>
   </select>
   いただいた日
   <select name="day">
     <option value="d1">1</option>
     <option value="d2">2</option>
     <option value="d3">3</option>
     <option value="d4">4</option>
     <option value="d5">5</option>
     <option value="d6">6</option>
     <option value="d7">7</option>
     <option value="d8">8</option>
     <option value="d9">9</option>
     <option value="d10">10</option>
     <option value="d11">11</option>
     <option value="d12">12</option>
     <option value="d13">13</option>
     <option value="d14">14</option>
     <option value="d15">15</option>
     <option value="d16">16</option>
     <option value="d17">17</option>
     <option value="d18">18</option>
     <option value="d19">19</option>
     <option value="d20">20</option>
     <option value="d21">21</option>
     <option value="d22">22</option>
     <option value="d23">23</option>
     <option value="d24">24</option>
     <option value="d25">25</option>
     <option value="d26">26</option>
     <option value="d27">27</option>
     <option value="d28">28</option>
     <option value="d29">29</option>
     <option value="d30">30</option>  
     <option value="d31">31</option>
   </select>
   贈り主　：　 <input type="text" name="who">さん
   贈られた理由：<input type="text" name="why">
   おおよその値段　：<input type="text" name="who">円ほど
   返礼が必要か　：
   <select name="needReturn">
     <option value="必要">必要</option>
     <option value="不必要">必要ではない</option
   </select>
   <input type="submit" value="頂ものの情報を記録">
 </form>

</body>
</html>