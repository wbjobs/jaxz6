<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>

<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>我的订单</title>
<link rel="stylesheet" href="css/bootstrap.min.css" type="text/css" />
<script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
<script src="js/bootstrap.min.js" type="text/javascript"></script>
<!-- custom css -->
<link rel="stylesheet" href="css/style.css" type="text/css" />

<style>
body {
	margin-top: 20px;
	margin: 0 auto;
}

.carousel-inner .item img {
	width: 100%;
	height: 300px;
}

.order-state-label {
	padding: 2px 8px;
	border-radius: 3px;
	font-size: 12px;
	color: #fff;
	display: inline-block;
	margin-left: 8px;
}
.label-warning { background-color: #f0ad4e; }
.label-primary { background-color: #337ab7; }
.label-info { background-color: #5bc0de; }
.label-success { background-color: #5cb85c; }
.label-default { background-color: #777; }
.label-danger { background-color: #d9534f; }

.order-actions {
	margin-top: 5px;
}
.order-actions .btn {
	margin-right: 5px;
}
</style>

<script type="text/javascript">
function userOrderAction(oid, action) {
	var messages = {
		pay: '确认支付此订单？',
		cancel: '确认取消此订单？取消后不可恢复。',
		confirm: '确认已收到货物？',
		complete: '确认完成此订单？'
	};
	if (!confirm(messages[action])) return;

	$.ajax({
		url: '${pageContext.request.contextPath}/order/' + action + '/' + oid,
		type: 'POST',
		dataType: 'json',
		success: function(res) {
			if (res.success) {
				alert(res.message);
				location.reload();
			} else {
				alert('操作失败: ' + res.message);
			}
		},
		error: function() { alert('请求失败，请重试'); }
	});
}
</script>
</head>

<body>


	<!-- header.jsp -->
	<jsp:include page="/header.jsp"></jsp:include>

	<div class="container">
		<div class="row">
			<div style="margin: 0 auto; margin-top: 10px; width: 950px;">
				<strong>我的订单</strong>
				<table class="table table-bordered">
					<c:forEach items="${orderList}" var="order">
						<tbody>
						<tr class="success">
							<th colspan="5">
								订单编号: ${order.oid}
								&nbsp;&nbsp;
								<span class="order-state-label ${order.stateCssClass}">${order.stateLabel}</span>
								<span class="order-actions" style="float:right;">
									<!-- Pending(0): pay + cancel -->
									<c:if test="${order.state == 0}">
										<button class="btn btn-xs btn-primary" onclick="userOrderAction('${order.oid}','pay')">去支付</button>
										<button class="btn btn-xs btn-default" onclick="userOrderAction('${order.oid}','cancel')">取消订单</button>
									</c:if>
									<!-- Shipped(2): confirm receipt -->
									<c:if test="${order.state == 2}">
										<button class="btn btn-xs btn-success" onclick="userOrderAction('${order.oid}','confirm')">确认收货</button>
									</c:if>
									<!-- Received(3): complete -->
									<c:if test="${order.state == 3}">
										<button class="btn btn-xs btn-info" onclick="userOrderAction('${order.oid}','complete')">完成订单</button>
									</c:if>
								</span>
							</th>
						</tr>
						<tr class="warning">
							<th>图片</th>
							<th>商品</th>
							<th>价格</th>
							<th>数量</th>
							<th>小计</th>
						</tr>
						<c:forEach items="${order.orderItems}" var="orderItem">
							<tr class="active">
								<td width="60" width="40%"><input type="hidden" name="id"
															  value="22"> <img src="${orderItem.product.pimage}" width="70"
																			   height="60"></td>
								<td width="30%"><a target="_blank">${orderItem.product.pname}</a></td>
								<td width="20%">￥${orderItem.product.shop_price}</td>
								<td width="10%">${orderItem.count}</td>
								<td width="15%"><span class="subtotal">￥${orderItem.subtotal}</span></td>
							</tr>
						</c:forEach>
						</tbody>
					</c:forEach>
				</table>
			</div>
		</div>
	</div>

	<!-- footer.jsp -->
	<jsp:include page="/footer.jsp"></jsp:include>

</body>

</html>
