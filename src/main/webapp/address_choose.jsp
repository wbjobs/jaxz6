<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>选择收货地址</title>
<link rel="stylesheet" href="css/bootstrap.min.css" type="text/css" />
<script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
<script src="js/bootstrap.min.js" type="text/javascript"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" />
<style>
body {
    margin-top: 20px;
    margin: 0 auto;
}
.address-card {
    border: 1px solid #ddd;
    border-radius: 5px;
    padding: 15px;
    margin-bottom: 15px;
    background: #fff;
}
.address-card:hover {
    border-color: #ff6600;
}
.address-card .default-badge {
    color: #ff6600;
    font-weight: bold;
}
</style>
</head>
<body>

    <!-- 引入header.jsp -->
    <jsp:include page="/header.jsp"></jsp:include>

    <div class="container">
        <div class="row">
            <div style="margin: 0 auto; margin-top: 10px; width: 950px;">
                <h3>选择收货地址</h3>

                <c:if test="${empty addressList}">
                    <div class="alert alert-info">
                        暂无收货地址，请先
                        <a href="${pageContext.request.contextPath}/address/list">添加地址</a>。
                    </div>
                </c:if>

                <c:forEach items="${addressList}" var="addr">
                    <div class="address-card">
                        <div class="row">
                            <div class="col-md-8">
                                <strong>${addr.name}</strong>&nbsp;&nbsp;
                                <span>${addr.telephone}</span>
                                <c:if test="${addr.is_default == 1}">
                                    <span class="default-badge">[默认地址]</span>
                                </c:if>
                                <br/>
                                <span>${addr.address}</span>
                            </div>
                            <div class="col-md-4" style="text-align: right; padding-top: 10px;">
                                <a href="${pageContext.request.contextPath}/submitOrder?addressId=${addr.aid}" class="btn btn-warning">选择此地址</a>
                            </div>
                        </div>
                    </div>
                </c:forEach>

                <hr/>
                <div style="text-align: center;">
                    <a href="${pageContext.request.contextPath}/address/list" class="btn btn-primary">新建地址</a>
                    &nbsp;&nbsp;
                    <a href="${pageContext.request.contextPath}/cart.jsp" class="btn btn-default">返回购物车</a>
                </div>
            </div>
        </div>
    </div>

    <!-- 引入footer.jsp -->
    <jsp:include page="/footer.jsp"></jsp:include>

</body>
</html>
