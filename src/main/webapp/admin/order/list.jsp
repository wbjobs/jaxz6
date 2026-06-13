<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<HTML>
	<HEAD>
		<meta http-equiv="Content-Language" content="zh-cn">
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<link href="${pageContext.request.contextPath}/css/Style1.css" rel="stylesheet" type="text/css" />
		<script language="javascript" src="${pageContext.request.contextPath}/js/public.js"></script>

		<!-- popup layer plugin -->
		<link href="${pageContext.request.contextPath}/css/popup_layer.css" type="text/css" rel="stylesheet"/>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.8.3.min.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/popup_layer.js"></script>
		<script type="text/javascript">
			$(function(){
				new PopupLayer({
					trigger:".clickedElement",
					popupBlk:"#showDiv",
					closeBtn:"#closeBtn",
					useOverlay:true
				});
			});

			function findOrderInfoByOid(oid){
				$("#showDivTab").html("");
				$("#shodDivOid").html("");
				$("#loading").css("display","block");

				$.post(
					"${pageContext.request.contextPath}/findOrderInfoByOid",
					{"oid":oid},
					function(data){
						$("#loading").css("display","none");

						var content = "<tr id='showTableTitle'><th width='20%'>图片</th><th width='25%'>商品</th><th width='20%'>价格</th><th width='15%'>数量</th><th width='20%'>小计</th></tr>";
						for(var i=0;i<data.length;i++){
							content+="<tr style='text-align: center;'>"+
							"<td>"+
								"<img src='${pageContext.request.contextPath}/"+data[i].product.pimage+"' width='70' height='60'>"+
							"</td>"+
							"<td><a target='_blank'>"+data[i].product.pname+"</a></td>"+
							"<td>￥"+data[i].product.shop_price+"</td>"+
							"<td>"+data[i].count+"</td>"+
							"<td><span class='subtotal'>￥"+data[i].subtotal+"</span></td>"+
							"</tr>";
						}

						$("#showDivTab").html(content);
						$("#shodDivOid").html(oid);
					},
					"json"
				);
			}

			// Select all checkbox
			function toggleSelectAll(source) {
				var checkboxes = document.getElementsByName('orderCheckbox');
				for (var i = 0; i < checkboxes.length; i++) {
					checkboxes[i].checked = source.checked;
				}
			}

			// Single order state action
			function adminOrderAction(oid, action) {
				if (!confirm('确认执行此操作？')) return;
				$.ajax({
					url: '${pageContext.request.contextPath}/admin/order/' + action + '/' + oid,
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

			// Bulk action
			function executeBulkAction() {
				var select = document.getElementById('bulkAction');
				var action = select.value;
				if (!action) { alert('请选择操作'); return; }

				var expectedState = select.options[select.selectedIndex].getAttribute('data-expected');
				var oids = [];
				var checkboxes = document.getElementsByName('orderCheckbox');
				for (var i = 0; i < checkboxes.length; i++) {
					if (checkboxes[i].checked && checkboxes[i].getAttribute('data-state') == expectedState) {
						oids.push(checkboxes[i].value);
					}
				}

				if (oids.length === 0) {
					alert('没有符合条件的订单');
					return;
				}

				if (!confirm('确认批量操作 ' + oids.length + ' 个订单？')) return;

				$.ajax({
					url: '${pageContext.request.contextPath}/admin/order/bulk',
					type: 'POST',
					traditional: true,
					data: { oids: oids, action: action, expectedState: expectedState },
					dataType: 'json',
					success: function(res) {
						alert(res.message);
						location.reload();
					},
					error: function() { alert('请求失败，请重试'); }
				});
			}
		</script>

		<style>
			.label { padding: 2px 8px; border-radius: 3px; font-size: 12px; color: #fff; display: inline-block; }
			.label-warning { background-color: #f0ad4e; }
			.label-primary { background-color: #337ab7; }
			.label-info { background-color: #5bc0de; }
			.label-success { background-color: #5cb85c; }
			.label-default { background-color: #777; }
			.label-danger { background-color: #d9534f; }
			.filter-bar { padding: 10px; background: #f5fafe; margin-bottom: 5px; }
			.filter-bar select { padding: 4px 8px; }
			.action-btn { padding: 2px 8px; margin: 1px; cursor: pointer; font-size: 12px; border: 1px solid #ccc; border-radius: 3px; }
			.action-btn-primary { background: #337ab7; color: #fff; border-color: #337ab7; }
			.action-btn-info { background: #5bc0de; color: #fff; border-color: #5bc0de; }
			.action-btn-danger { background: #d9534f; color: #fff; border-color: #d9534f; }
			.action-btn-warning { background: #f0ad4e; color: #fff; border-color: #f0ad4e; }
			.bulk-bar { padding: 10px; background: #f5fafe; margin-top: 5px; }
			.bulk-bar select { padding: 4px 8px; }
			.bulk-bar button { padding: 4px 12px; }
		</style>
	</HEAD>
	<body>

		<form id="Form1" name="Form1" action="${pageContext.request.contextPath}/user/list.jsp" method="post">
			<table cellSpacing="1" cellPadding="0" width="100%" align="center" bgColor="#f5fafe" border="0">
				<TBODY>
					<tr>
						<td class="ta_01" align="center" bgColor="#afd1f3">
							<strong>订单列表</strong>
						</TD>
					</tr>

					<!-- Status Filter Bar -->
					<tr>
						<td class="ta_01">
							<div class="filter-bar">
								<form id="filterForm" action="${pageContext.request.contextPath}/findAllOrders" method="get" style="margin:0;">
									<strong>状态筛选：</strong>
									<select name="state" onchange="document.getElementById('filterForm').submit();">
										<option value="">全部状态</option>
										<c:forEach var="s" items="${allStates}">
											<option value="${s.code}" ${currentState != null && currentState == s.code ? 'selected' : ''}>${s.label}</option>
										</c:forEach>
									</select>
								</form>
							</div>
						</td>
					</tr>

					<tr>
						<td class="ta_01" align="center" bgColor="#f5fafe">
							<table cellspacing="0" cellpadding="1" rules="all"
								bordercolor="gray" border="1" id="DataGrid1"
								style="BORDER-RIGHT: gray 1px solid; BORDER-TOP: gray 1px solid; BORDER-LEFT: gray 1px solid; WIDTH: 100%; WORD-BREAK: break-all; BORDER-BOTTOM: gray 1px solid; BORDER-COLLAPSE: collapse; BACKGROUND-COLOR: #f5fafe; WORD-WRAP: break-word">
								<tr
									style="FONT-WEIGHT: bold; FONT-SIZE: 12pt; HEIGHT: 25px; BACKGROUND-COLOR: #afd1f3">

									<td align="center" width="4%">
										<input type="checkbox" id="selectAll" onclick="toggleSelectAll(this)" />
									</td>
									<td align="center" width="6%">
										序号
									</td>
									<td align="center" width="12%">
										订单编号
									</td>
									<td align="center" width="8%">
										订单金额
									</td>
									<td align="center" width="8%">
										收货人
									</td>
									<td align="center" width="8%">
										订单状态
									</td>
									<td align="center" width="20%">
										操作
									</td>
									<td align="center" width="34%">
										订单详情
									</td>
								</tr>

								<c:forEach items="${orderList}" var="order" varStatus="vs">

									<tr onmouseover="this.style.backgroundColor = 'white'"
										onmouseout="this.style.backgroundColor = '#F5FAFE';">
										<td align="center">
											<input type="checkbox" name="orderCheckbox" value="${order.oid}" data-state="${order.state}" />
										</td>
										<td align="center">
											${vs.count}
										</td>
										<td align="center">
											${order.oid}
										</td>
										<td align="center">
											${order.total}
										</td>
										<td align="center">
											${order.name}
										</td>
										<td align="center">
											<span class="label ${order.stateCssClass}">${order.stateLabel}</span>
										</td>
										<td align="center">
											<c:if test="${order.state == 0}">
												<input type="button" value="标记已付款" class="action-btn action-btn-primary" onclick="adminOrderAction('${order.oid}','pay')"/>
											</c:if>
											<c:if test="${order.state == 1}">
												<input type="button" value="发货" class="action-btn action-btn-info" onclick="adminOrderAction('${order.oid}','ship')"/>
												<input type="button" value="退款" class="action-btn action-btn-danger" onclick="adminOrderAction('${order.oid}','refund')"/>
											</c:if>
											<c:if test="${order.state == 6}">
												<input type="button" value="重置为待支付" class="action-btn action-btn-warning" onclick="adminOrderAction('${order.oid}','reset')"/>
											</c:if>
											<c:if test="${order.state == 2 || order.state == 3 || order.state == 4 || order.state == 5}">
												<span style="color:#999;">—</span>
											</c:if>
										</td>
										<td align="center">
											<input type="button" value="订单详情" class="clickedElement" onclick="findOrderInfoByOid('${order.oid}')"/>
										</td>
									</tr>
								</c:forEach>

							</table>
						</td>
					</tr>

					<!-- Bulk Action Bar -->
					<tr>
						<td class="ta_01">
							<div class="bulk-bar">
								<strong>批量操作：</strong>
								<select id="bulkAction">
									<option value="">-- 请选择 --</option>
									<option value="ship" data-expected="1">批量发货（已支付订单）</option>
									<option value="refund" data-expected="1">批量退款（已支付订单）</option>
								</select>
								<button type="button" onclick="executeBulkAction()">执行</button>
							</div>
						</td>
					</tr>

				</TBODY>
			</table>
		</form>

		<!-- Popup Layer -->
        <div id="showDiv" class="blk" style="display:none;">
            <div class="main">
                <h2>订单编号：<span id="shodDivOid" style="font-size: 13px;color: #999">123456789</span></h2>
                <a href="javascript:void(0);" id="closeBtn" class="closeBtn">关闭</a>
                <div id="loading" style="padding-top:30px;text-align: center;">
                	<img alt="" style="width:100px;height:100px;" src="${pageContext.request.contextPath}/images/loading.gif">
                </div>
				<div style="padding:20px;">
					<table id="showDivTab" style="width:100%">

					</table>
				</div>
            </div>
        </div>


	</body>
</HTML>
