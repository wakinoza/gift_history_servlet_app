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
   いただいた品物 <input type="text" name="what">
   いただいた月　 
   <select name="month">
     <option value="1">1</option>
     <option value="2">2</option>
     <option value="3">3</option>
     <option value="4">4</option>
     <option value="5">5</option>
     <option value="6">6</option>
     <option value="7">7</option>
     <option value="8">8</option>
     <option value="9">9</option>
     <option value="10">10</option
     <option value="11">11</option>
     <option value="12">12</option>
   </select>
   いただいた日
   <select name="day">
     <option value="1">1</option>
     <option value="2">2</option>
     <option value="3">3</option>
     <option value="4">4</option>
     <option value="5">5</option>
     <option value="6">6</option>
     <option value="7">7</option>
     <option value="8">8</option>
     <option value="9">9</option>
     <option value="10">10</option>
     <option value="11">11</option>
     <option value="12">12</option>
     <option value="13">13</option>
     <option value="14">14</option>
     <option value="15">15</option>
     <option value="16">16</option>
     <option value="17">17</option>
     <option value="18">18</option>
     <option value="19">19</option>
     <option value="20">20</option>
     <option value="21">21</option>
     <option value="22">22</option>
     <option value="23">23</option>
     <option value="24">24</option>
     <option value="25">25</option>
     <option value="26">26</option>
     <option value="27">27</option>
     <option value="28">28</option>
     <option value="29">29</option>
     <option value="30">30</option>  
     <option value="31">31</option>
   </select>
   贈り主　  　 <input type="text" name="who">さん
   贈られた理由 <input type="text" name="why">
   おおよその値段<input type="text" name="howMuch">円ほど
   返礼が必要か
   <select name="needReturn">
     <option value="必要">必要</option>
     <option value="不必要">必要ではない</option
   </select>
   <input type="submit" value="頂ものの情報を記録">
 </form>

</body>
</html>