<%@ page import="com.es.test.Information" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    // 계산하지 않음(이미 모델에서 다 함)
    // 값만 받는 곳
    Information infor = (Information) request.getAttribute("information");
%>

<h1>- 회원 정보 확인 -</h1>
<h1>이름 : <%=infor.getName()%></h1>
<h1>나이 : <%=infor.getAge()%></h1>
<h1>성별 : <%=infor.getGender()%></h1>
<h1>취미 : <%=infor.getInter()%></h1>

</body>
</html>
