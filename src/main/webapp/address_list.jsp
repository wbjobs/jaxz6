<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>收货地址管理</title>
<link rel="stylesheet" href="css/bootstrap.min.css" type="text/css" />
<script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
<script src="js/bootstrap.min.js" type="text/javascript"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" />
<style>
body {
	margin-top: 20px;
	margin: 0 auto;
}
</style>
</head>

<body>

	<!-- 引入header.jsp -->
	<jsp:include page="/header.jsp"></jsp:include>

	<div class="container">
		<div class="row">
			<div style="margin: 0 auto; margin-top: 10px; width: 950px;">
				<strong>我的收货地址</strong>
				<a href="${ctx}/address/addUI" class="btn btn-primary btn-sm"
					style="float: right;">新增地址</a>

				<table class="table table-bordered" style="margin-top: 10px;">
					<tbody>
						<tr class="warning">
							<th>收货人</th>
							<th>电话</th>
							<th>收货地址</th>
							<th>默认</th>
							<th>操作</th>
						</tr>
						<c:forEach items="${addressList}" var="addr">
							<tr class="active">
								<td>${addr.name}</td>
								<td>${addr.telephone}</td>
								<td>${addr.address}</td>
								<td>
									<c:if test="${addr.is_default == 1}">
										<span style="color: #ff6600;">默认</span>
									</c:if>
								</td>
								<td>
									<c:if test="${addr.is_default != 1}">
										<a href="${ctx}/address/setDefault?aid=${addr.aid}">设为默认</a>&nbsp;|&nbsp;
									</c:if>
									<a href="${ctx}/address/editUI?aid=${addr.aid}">编辑</a>&nbsp;|&nbsp;
									<a href="${ctx}/address/delete?aid=${addr.aid}"
										onclick="return confirm('确定删除该地址？');">删除</a>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>

				<c:if test="${empty addressList}">
					<div style="margin-top: 10px;">您还没有收货地址，请点击右上角「新增地址」。</div>
				</c:if>
			</div>
		</div>
	</div>

	<!-- 引入footer.jsp -->
	<jsp:include page="/footer.jsp"></jsp:include>

</body>

</html>
