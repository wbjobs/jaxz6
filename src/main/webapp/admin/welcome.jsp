<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<HTML>
	<HEAD>
		<meta http-equiv="Content-Language" content="zh-cn">
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<link href="${pageContext.request.contextPath}/css/Style1.css" rel="stylesheet" type="text/css" />
		<style type="text/css">
			body { margin:0; background-color:#ffffff; font-size:12px; color:#000000; }
			.dash-wrap { padding:10px; }
			.dash-title { background-color:#afd1f3; font-weight:bold; text-align:center;
				padding:6px 0; border:1px solid #9ec4e8; }
			/* 统计卡片 */
			.stat-table { margin:10px 0; border-collapse:separate; border-spacing:8px 0; }
			.stat-card { background-color:#f5fafe; border:1px solid #afd1f3;
				padding:14px 10px; text-align:center; vertical-align:top; }
			.stat-card .num { font-size:22px; font-weight:bold; color:#1a6fa3; }
			.stat-card .lbl { font-size:12px; color:#666666; margin-top:6px; }
			/* 数据表格区块 */
			.section { margin-top:14px; }
			.section .hd { background-color:#afd1f3; font-weight:bold; text-align:center; padding:5px 0; }
			.grid { border:1px solid gray; border-collapse:collapse; width:100%;
				background-color:#f5fafe; word-break:break-all; word-wrap:break-word; }
			.grid th { background-color:#afd1f3; font-weight:bold; height:25px; }
			.grid td { text-align:center; height:22px; border:1px solid gray; }
			.grid tr.row:hover { background-color:#ffffff; }
			.empty-cell { text-align:center; color:#999999; padding:18px 0; }
			/* 空状态 */
			.empty-wrap { text-align:center; padding-top:90px; }
			.empty-card { display:inline-block; padding:34px 60px; background-color:#f5fafe;
				border:1px solid #afd1f3; }
			.empty-title { font-size:18px; font-weight:bold; color:#1a6fa3; }
			.empty-sub { font-size:13px; color:#888888; margin-top:10px; }
		</style>
	</HEAD>
	<body>
		<div class="dash-wrap">
			<div class="dash-title">数据看板</div>

			<c:choose>
				<%-- ===== 没有任何订单：友好空状态，不显示成片的 0 ===== --%>
				<c:when test="${!hasData}">
					<div class="empty-wrap">
						<div class="empty-card">
							<div class="empty-title">还没有订单数据</div>
							<div class="empty-sub">添加商品并等待第一笔订单后，这里会自动显示统计数据。</div>
						</div>
					</div>
				</c:when>

				<%-- ===== 有订单：展示完整看板 ===== --%>
				<c:otherwise>
					<!-- KPI 卡片：总订单数、总营收、各状态订单数 -->
					<table class="stat-table" width="100%">
						<tr>
							<td class="stat-card">
								<div class="num">${totalOrders}</div>
								<div class="lbl">总订单数</div>
							</td>
							<td class="stat-card">
								<div class="num">￥<fmt:formatNumber value="${totalRevenue}" pattern="#,##0.00"/></div>
								<div class="lbl">总营收（已付款）</div>
							</td>
							<c:forEach items="${statusCounts}" var="s">
								<td class="stat-card">
									<div class="num">${s.cnt}</div>
									<div class="lbl">
										<c:choose>
											<c:when test="${s.state == 1}">已付款</c:when>
											<c:when test="${s.state == 0}">未付款</c:when>
											<c:otherwise>状态 ${s.state}</c:otherwise>
										</c:choose>
									</div>
								</td>
							</c:forEach>
						</tr>
					</table>

					<!-- 热销商品 Top10（按已付款订单销量） -->
					<div class="section">
						<div class="hd">热销商品 Top10</div>
						<table class="grid">
							<tr>
								<th width="10%">排名</th>
								<th width="15%">商品图片</th>
								<th width="40%">商品名称</th>
								<th width="15%">销量</th>
								<th width="20%">销售额</th>
							</tr>
							<c:forEach items="${hotProducts}" var="p" varStatus="vs">
								<tr class="row">
									<td>${vs.count}</td>
									<td>
										<img width="40" height="45"
											src="${pageContext.request.contextPath}/${p.pimage}">
									</td>
									<td>${p.pname}</td>
									<td>${p.totalCount}</td>
									<td>￥<fmt:formatNumber value="${p.totalAmount}" pattern="#,##0.00"/></td>
								</tr>
							</c:forEach>
							<c:if test="${empty hotProducts}">
								<tr>
									<td class="empty-cell" colspan="5">暂无已付款订单</td>
								</tr>
							</c:if>
						</table>
					</div>

					<!-- 最近订单 -->
					<div class="section">
						<div class="hd">最近订单</div>
						<table class="grid">
							<tr>
								<th width="28%">订单编号</th>
								<th width="20%">下单时间</th>
								<th width="17%">订单金额</th>
								<th width="15%">订单状态</th>
								<th width="20%">收货人</th>
							</tr>
							<c:forEach items="${recentOrders}" var="o">
								<tr class="row">
									<td>${o.oid}</td>
									<td><fmt:formatDate value="${o.orderTime}" pattern="yyyy-MM-dd HH:mm"/></td>
									<td>￥<fmt:formatNumber value="${o.total}" pattern="#,##0.00"/></td>
									<td>${o.state == 0 ? '未付款' : '已付款'}</td>
									<td>${o.name}</td>
								</tr>
							</c:forEach>
							<c:if test="${empty recentOrders}">
								<tr>
									<td class="empty-cell" colspan="5">暂无订单</td>
								</tr>
							</c:if>
						</table>
					</div>
				</c:otherwise>
			</c:choose>
		</div>
	</body>
</HTML>
