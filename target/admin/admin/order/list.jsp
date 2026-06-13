<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<HTML>
	<HEAD>
		<meta http-equiv="Content-Language" content="zh-cn">
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<link href="${pageContext.request.contextPath}/css/Style1.css" rel="stylesheet" type="text/css" />
		<script language="javascript" src="${pageContext.request.contextPath}/js/public.js"></script>

		<!-- 弹出层插件 -->
		<link href="${pageContext.request.contextPath}/css/popup_layer.css" type="text/css" rel="stylesheet"/>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.8.3.min.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/popup_layer.js"></script>
		<!-- 调用插件弹出层的方法 -->
		<script type="text/javascript">
			var ctxPath = "${pageContext.request.contextPath}";

			$(function(){
				//弹出层插件调用
				new PopupLayer({
					trigger:".clickedElement",//触发点 点击谁弹出div
					popupBlk:"#showDiv",//弹出哪个div
					closeBtn:"#closeBtn",//关闭按钮
					useOverlay:true
				});

				//全选/反选
				$("#checkAll").click(function(){
					$(".rowCheck").prop("checked", this.checked);
				});
			});

			//点击按钮查询某个订单的详情
			function findOrderInfoByOid(oid){
				//清理上一次显示的内容覆盖
				$("#showDivTab").html("");
				$("#shodDivOid").html("");
				$("#loading").css("display","block");


				//ajax异步访问数据
				$.post(
					"${pageContext.request.contextPath }/findOrderInfoByOid",
					{"oid":oid},
					function(data){

						//隐藏加载图片
						$("#loading").css("display","none");

						/*[
						 * 	{"shop_price":4499.0,"count":2,"pname":"联想（Lenovo）小新V3000经典版","pimage":"products/1/c_0034.jpg","subtotal":8998.0},
						 *  {"shop_price":2599.0,"count":1,"pname":"华为 Ascend Mate7","pimage":"products/1/c_0010.jpg","subtotal":2599.0}
						 *]*/
						var content = "<tr id='showTableTitle'><th width='20%'>图片</th><th width='25%'>商品</th><th width='20%'>价格</th><th width='15%'>数量</th><th width='20%'>小计</th></tr>";
						for(var i=0;i<data.length;i++){
							content+="<tr style='text-align: center;'>"+
							"<td>"+
								"<img src='${pageContext.request.contextPath }/"+data[i].product.pimage+"' width='70' height='60'>"+
							"</td>"+
							"<td><a target='_blank'>"+data[i].product.pname+"</a></td>"+
							"<td>￥"+data[i].product.shop_price+"</td>"+
							"<td>"+data[i].count+"</td>"+
							"<td><span class='subtotal'>￥"+data[i].subtotal+"</span></td>"+
							"</tr>";
						}

						$("#showDivTab").html(content);

						//订单编号
						$("#shodDivOid").html(oid);

					},
					"json"
				);
			}

			//跳转到带筛选条件的订单列表
			function applyFilter(){
				var v = document.getElementById("stateFilter").value;
				window.location.href = ctxPath + "/findAllOrders" + (v === "" ? "" : ("?state=" + v));
			}

			//执行状态流转（单条或批量）
			function changeOrderState(action, oids){
				if(!oids || oids.length === 0){
					alert("请先选择订单");
					return;
				}
				$.post(
					ctxPath + "/admin/changeOrderState",
					{"action": action, "oids": oids},
					function(data){
						alert(data.message);
						window.location.reload();
					},
					"json"
				);
			}

			//单条操作
			function singleAction(action, oid){
				changeOrderState(action, oid);
			}

			//批量操作：收集所有勾选的订单号
			function batchAction(action){
				var oids = [];
				$(".rowCheck:checked").each(function(){
					oids.push($(this).val());
				});
				if(oids.length === 0){
					alert("请先勾选要操作的订单");
					return;
				}
				changeOrderState(action, oids.join(","));
			}
		</script>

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

					<!-- 状态筛选 + 批量操作 工具栏 -->
					<tr>
						<td class="ta_01" bgColor="#f5fafe" style="padding:6px;">
							状态筛选：
							<select id="stateFilter">
								<option value="" ${selectedState==null?"selected":""}>全部状态</option>
								<c:forEach items="${statusList}" var="st">
									<option value="${st.code}" ${selectedState==st.code?"selected":""}>${st.label}</option>
								</c:forEach>
							</select>
							<input type="button" value="筛选" onclick="applyFilter()"/>
							&nbsp;&nbsp;|&nbsp;&nbsp;
							批量操作：
							<input type="button" value="确认支付" onclick="batchAction('pay')"/>
							<input type="button" value="发货" onclick="batchAction('ship')"/>
							<input type="button" value="确认收货" onclick="batchAction('receive')"/>
							<input type="button" value="完成" onclick="batchAction('complete')"/>
							<input type="button" value="取消" onclick="batchAction('cancel')"/>
							<input type="button" value="退款" onclick="batchAction('refund')"/>
						</td>
					</tr>

					<tr>
						<td class="ta_01" align="center" bgColor="#f5fafe">
							<table cellspacing="0" cellpadding="1" rules="all"
								bordercolor="gray" border="1" id="DataGrid1"
								style="BORDER-RIGHT: gray 1px solid; BORDER-TOP: gray 1px solid; BORDER-LEFT: gray 1px solid; WIDTH: 100%; WORD-BREAK: break-all; BORDER-BOTTOM: gray 1px solid; BORDER-COLLAPSE: collapse; BACKGROUND-COLOR: #f5fafe; WORD-WRAP: break-word">
								<tr
									style="FONT-WEIGHT: bold; FONT-SIZE: 12pt; HEIGHT: 25px; BACKGROUND-COLOR: #afd1f3">

									<td align="center" width="5%">
										<input type="checkbox" id="checkAll"/>
									</td>
									<td align="center" width="8%">
										序号
									</td>
									<td align="center" width="20%">
										订单编号
									</td>
									<td align="center" width="10%">
										订单金额
									</td>
									<td align="center" width="10%">
										收货人
									</td>
									<td align="center" width="10%">
										订单状态
									</td>
									<td align="center" width="20%">
										操作
									</td>
									<td align="center" width="17%">
										订单详情
									</td>
								</tr>

								<c:forEach items="${orderList }" var="order" varStatus="vs">

									<tr onmouseover="this.style.backgroundColor = 'white'"
										onmouseout="this.style.backgroundColor = '#F5FAFE';">
										<td style="HEIGHT: 22px" align="center">
											<input type="checkbox" class="rowCheck" value="${order.oid }"/>
										</td>
										<td style="CURSOR: hand; HEIGHT: 22px" align="center">
											${vs.count }
										</td>
										<td style="CURSOR: hand; HEIGHT: 22px" align="center">
											${order.oid }
										</td>
										<td style="CURSOR: hand; HEIGHT: 22px" align="center">
											${order.total }
										</td>
										<td style="CURSOR: hand; HEIGHT: 22px" align="center">
											${order.name }
										</td>
										<td style="CURSOR: hand; HEIGHT: 22px" align="center">
											${order.stateLabel }
										</td>
										<td style="HEIGHT: 22px" align="center">
											<c:choose>
												<c:when test="${order.state==0}">
													<a href="javascript:void(0)" onclick="singleAction('pay','${order.oid }')">确认支付</a>
													<a href="javascript:void(0)" onclick="singleAction('cancel','${order.oid }')">取消</a>
												</c:when>
												<c:when test="${order.state==1}">
													<a href="javascript:void(0)" onclick="singleAction('ship','${order.oid }')">发货</a>
													<a href="javascript:void(0)" onclick="singleAction('refund','${order.oid }')">退款</a>
												</c:when>
												<c:when test="${order.state==2}">
													<a href="javascript:void(0)" onclick="singleAction('receive','${order.oid }')">确认收货</a>
												</c:when>
												<c:when test="${order.state==3}">
													<a href="javascript:void(0)" onclick="singleAction('complete','${order.oid }')">完成</a>
												</c:when>
												<c:otherwise>—</c:otherwise>
											</c:choose>
										</td>
										<td align="center" style="HEIGHT: 22px">
											<input type="button" value="订单详情" class="clickedElement" onclick="findOrderInfoByOid('${order.oid }')"/>
										</td>
									</tr>
								</c:forEach>



							</table>
						</td>
					</tr>

				</TBODY>
			</table>
		</form>

		<!-- 弹出层 HaoHao added -->
        <div id="showDiv" class="blk" style="display:none;">
            <div class="main">
                <h2>订单编号：<span id="shodDivOid" style="font-size: 13px;color: #999">123456789</span></h2>
                <a href="javascript:void(0);" id="closeBtn" class="closeBtn">关闭</a>
                <div id="loading" style="padding-top:30px;text-align: center;">
                	<img alt="" style="width:100px;height:100px;" src="${pageContext.request.contextPath }/images/loading.gif">
                </div>
				<div style="padding:20px;">
					<table id="showDivTab" style="width:100%">

					</table>
				</div>
            </div>

        </div>


	</body>
</HTML>
