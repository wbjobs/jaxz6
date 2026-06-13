<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>编辑收货地址</title>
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
			<div style="margin: 0 auto; margin-top: 10px; width: 700px;">
				<strong>编辑收货地址</strong>

				<c:if test="${not empty addressError}">
					<div style="color: red; margin-top: 10px;">${addressError}</div>
				</c:if>

				<form class="form-horizontal" action="${ctx}/address/update"
					method="post" style="margin-top: 15px;">
					<input type="hidden" name="aid" value="${address.aid}" />
					<div class="form-group">
						<label class="col-sm-2 control-label">收货人</label>
						<div class="col-sm-6">
							<input type="text" class="form-control" name="name"
								value="${address.name}" placeholder="请输入收货人姓名" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label">手机号</label>
						<div class="col-sm-6">
							<input type="text" class="form-control" name="telephone"
								value="${address.telephone}" placeholder="请输入手机号" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label">收货地址</label>
						<div class="col-sm-6">
							<input type="text" class="form-control" name="address"
								value="${address.address}" placeholder="请输入详细收货地址" />
						</div>
					</div>
					<div class="form-group">
						<div class="col-sm-offset-2 col-sm-6">
							<label class="checkbox-inline"> <input type="checkbox"
								name="is_default" value="1"
								${address.is_default == 1 ? 'checked' : ''} /> 设为默认地址
							</label>
						</div>
					</div>
					<div class="form-group">
						<div class="col-sm-offset-2 col-sm-6">
							<button type="submit" class="btn btn-primary">保存</button>
							<a href="${ctx}/address/list" class="btn btn-default">返回列表</a>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>

	<!-- 引入footer.jsp -->
	<jsp:include page="/footer.jsp"></jsp:include>

</body>

</html>
