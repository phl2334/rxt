<%--
  Created by IntelliJ IDEA.
  User: l
  Date: 2026/11/13
  Time: 17:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
1.查询所有数据:<a href = "${pageContext.request.contextPath}/list">查询所有数据</a><br/>
2.添加数据:
<form action="${pageContext.request.contextPath}/add" method="post">
    <input type="submit" value="添加数据">
</form>
3. 更新数据：
<form action="${pageContext.request.contextPath}/update" method="post">
    <input type = "hidden" name = "_method" value = "put">
    <input type="submit" value="更新数据">
</form>
4. 根据名字修改年龄：
<form action="${pageContext.request.contextPath}/updateByWrapper" method="post">
    <input type = "hidden" name = "_method" value = "put">
    <input type="submit" value="修改张三的年龄">
</form>

5.删除数据：
<form action="${pageContext.request.contextPath}/30" method="post">
    <input type = "hidden" name = "_method" value = "delete">
    <input type="submit" value="根据id删除数据">
</form>
</body>
</html>
