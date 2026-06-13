<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>数据看板</title>
    <style type="text/css">
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: "Microsoft YaHei", "Helvetica Neue", Arial, sans-serif;
            background: #f0f2f5;
            color: #333;
            padding: 20px;
        }
        .page-title {
            font-size: 22px;
            font-weight: 600;
            color: #1a1a1a;
            margin-bottom: 20px;
            padding-bottom: 12px;
            border-bottom: 2px solid #278296;
            display: inline-block;
        }

        /* ---- 统计卡片 ---- */
        .card-row {
            display: flex;
            gap: 16px;
            margin-bottom: 24px;
            flex-wrap: wrap;
        }
        .stat-card {
            flex: 1;
            min-width: 180px;
            background: #fff;
            border-radius: 8px;
            padding: 20px 24px;
            box-shadow: 0 1px 4px rgba(0,0,0,.08);
            position: relative;
            overflow: hidden;
        }
        .stat-card::before {
            content: '';
            position: absolute;
            left: 0; top: 0; bottom: 0;
            width: 4px;
        }
        .stat-card.orders::before   { background: #278296; }
        .stat-card.revenue::before  { background: #e6a23c; }
        .stat-card.paid::before     { background: #67c23a; }
        .stat-card.unpaid::before   { background: #f56c6c; }

        .stat-label {
            font-size: 13px;
            color: #909399;
            margin-bottom: 8px;
        }
        .stat-value {
            font-size: 28px;
            font-weight: 700;
            color: #1a1a1a;
        }
        .stat-value.revenue-val {
            font-size: 24px;
        }
        .stat-unit {
            font-size: 14px;
            font-weight: 400;
            color: #909399;
            margin-left: 2px;
        }

        /* ---- 内容区块 ---- */
        .section-row {
            display: flex;
            gap: 16px;
            margin-bottom: 24px;
            flex-wrap: wrap;
        }
        .section-block {
            flex: 1;
            min-width: 360px;
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 1px 4px rgba(0,0,0,.08);
            padding: 20px 24px;
        }
        .section-title {
            font-size: 16px;
            font-weight: 600;
            color: #1a1a1a;
            margin-bottom: 16px;
            padding-left: 10px;
            border-left: 3px solid #278296;
        }

        /* ---- 表格 ---- */
        .data-table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13px;
        }
        .data-table thead th {
            background: #f5f7fa;
            color: #606266;
            font-weight: 600;
            padding: 10px 12px;
            text-align: left;
            border-bottom: 1px solid #ebeef5;
        }
        .data-table tbody td {
            padding: 10px 12px;
            border-bottom: 1px solid #ebeef5;
            color: #333;
        }
        .data-table tbody tr:hover {
            background: #f5f7fa;
        }
        .rank-badge {
            display: inline-block;
            width: 22px;
            height: 22px;
            line-height: 22px;
            text-align: center;
            border-radius: 50%;
            font-size: 12px;
            font-weight: 600;
            color: #fff;
            background: #c0c4cc;
        }
        .rank-1 { background: #e6a23c; }
        .rank-2 { background: #909399; }
        .rank-3 { background: #b8823a; }

        /* ---- 状态标签 ---- */
        .state-tag {
            display: inline-block;
            padding: 2px 10px;
            border-radius: 10px;
            font-size: 12px;
            font-weight: 500;
        }
        .state-paid   { background: #f0f9eb; color: #67c23a; }
        .state-unpaid { background: #fef0f0; color: #f56c6c; }

        /* ---- 空状态 ---- */
        .empty-state {
            text-align: center;
            padding: 80px 20px;
        }
        .empty-icon {
            font-size: 64px;
            color: #dcdfe6;
            margin-bottom: 20px;
            line-height: 1;
        }
        .empty-title {
            font-size: 18px;
            color: #909399;
            margin-bottom: 10px;
        }
        .empty-desc {
            font-size: 14px;
            color: #c0c4cc;
        }

        /* ---- 最近订单完整宽度 ---- */
        .full-width {
            flex-basis: 100%;
            min-width: 100%;
        }

        .oid-cell {
            font-family: Consolas, "Courier New", monospace;
            font-size: 12px;
            color: #909399;
        }
    </style>
</head>
<body>

<div class="page-title">数据看板</div>

<c:choose>
    <%-- ============ 无订单：空状态 ============ --%>
    <c:when test="${!hasOrders}">
        <div class="empty-state">
            <div class="empty-icon">&#128230;</div>
            <div class="empty-title">还没有任何订单</div>
            <div class="empty-desc">当有新订单产生后，统计数据将自动显示在这里</div>
        </div>
    </c:when>

    <%-- ============ 有订单：正常看板 ============ --%>
    <c:otherwise>

        <%-- 统计卡片 --%>
        <div class="card-row">
            <div class="stat-card orders">
                <div class="stat-label">总订单数</div>
                <div class="stat-value">${totalOrders}<span class="stat-unit">笔</span></div>
            </div>
            <div class="stat-card revenue">
                <div class="stat-label">总营收</div>
                <div class="stat-value revenue-val">
                    &yen; <fmt:formatNumber value="${totalRevenue}" type="number" maxFractionDigits="2" minFractionDigits="2"/>
                </div>
            </div>
            <div class="stat-card paid">
                <div class="stat-label">已付款订单</div>
                <div class="stat-value">${paidCount}<span class="stat-unit">笔</span></div>
            </div>
            <div class="stat-card unpaid">
                <div class="stat-label">未付款订单</div>
                <div class="stat-value">${unpaidCount}<span class="stat-unit">笔</span></div>
            </div>
        </div>

        <%-- 热销 Top10 --%>
        <div class="section-row">
            <div class="section-block">
                <div class="section-title">热销商品 Top 10</div>
                <c:choose>
                    <c:when test="${empty topProducts}">
                        <div style="text-align:center; padding:30px 0; color:#c0c4cc;">暂无销售数据</div>
                    </c:when>
                    <c:otherwise>
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th width="60">排名</th>
                                    <th>商品名称</th>
                                    <th width="100" style="text-align:right">销量</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${topProducts}" var="item" varStatus="vs">
                                    <tr>
                                        <td>
                                            <span class="rank-badge <c:if test='${vs.count le 3}'>rank-${vs.count}</c:if>">${vs.count}</span>
                                        </td>
                                        <td>${item.pname}</td>
                                        <td style="text-align:right; font-weight:600;">${item.total_count}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <%-- 最近订单 --%>
        <div class="section-row">
            <div class="section-block full-width">
                <div class="section-title">最近订单</div>
                <table class="data-table">
                    <thead>
                        <tr>
                            <th width="180">订单号</th>
                            <th width="160">下单时间</th>
                            <th width="100" style="text-align:right">金额</th>
                            <th width="80" style="text-align:center">状态</th>
                            <th>收货人</th>
                            <th>联系电话</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${recentOrders}" var="order">
                            <tr>
                                <td class="oid-cell">${order.oid}</td>
                                <td>${dateFmt.format(order.orderTime)}</td>
                                <td style="text-align:right; font-weight:600;">
                                    &yen; <fmt:formatNumber value="${order.total}" type="number" maxFractionDigits="2" minFractionDigits="2"/>
                                </td>
                                <td style="text-align:center;">
                                    <c:choose>
                                        <c:when test="${order.state == 1}">
                                            <span class="state-tag state-paid">已付款</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="state-tag state-unpaid">未付款</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${order.name}</td>
                                <td>${order.telephone}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>

    </c:otherwise>
</c:choose>

</body>
</html>
