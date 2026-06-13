<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<HTML>
<HEAD>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="${pageContext.request.contextPath}/css/Style1.css" rel="stylesheet" type="text/css" />
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
    <script type="text/javascript">
        function addDiscount() {
            window.location.href = "${pageContext.request.contextPath}/adminAddDiscountUI";
        }
        function delDiscount(ruleId) {
            if (confirm("确认删除此折扣规则？")) {
                location.href = "${pageContext.request.contextPath}/adminDelDiscount?ruleId=" + ruleId;
            }
        }
    </script>
</HEAD>
<body>
<br>
<table cellSpacing="1" cellPadding="0" width="100%" align="center" bgColor="#f5fafe" border="0">
    <TBODY>
    <tr>
        <td class="ta_01" align="center" bgColor="#afd1f3"><strong>折扣规则列表</strong></td>
    </tr>
    <tr>
        <td class="ta_01" align="right">
            <button type="button" class="button_add" onclick="addDiscount()">添加</button>
        </td>
    </tr>
    <tr>
        <td class="ta_01" align="center" bgColor="#f5fafe">
            <table cellspacing="0" cellpadding="1" rules="all" bordercolor="gray" border="1"
                   style="BORDER-RIGHT:gray 1px solid;BORDER-TOP:gray 1px solid;BORDER-LEFT:gray 1px solid;WIDTH:100%;WORD-BREAK:break-all;BORDER-BOTTOM:gray 1px solid;BORDER-COLLAPSE:collapse;BACKGROUND-COLOR:#f5fafe">
                <tr style="FONT-WEIGHT:bold;FONT-SIZE:12pt;HEIGHT:25px;BACKGROUND-COLOR:#afd1f3">
                    <td align="center" width="5%">序号</td>
                    <td align="center" width="15%">规则名称</td>
                    <td align="center" width="10%">类型</td>
                    <td align="center" width="10%">折扣值</td>
                    <td align="center" width="10%">最低消费</td>
                    <td align="center" width="10%">适用分类</td>
                    <td align="center" width="12%">开始时间</td>
                    <td align="center" width="12%">结束时间</td>
                    <td align="center" width="6%">状态</td>
                    <td align="center" width="5%">编辑</td>
                    <td align="center" width="5%">删除</td>
                </tr>
                <c:forEach items="${ruleList}" var="rule" varStatus="vs">
                    <tr onmouseover="this.style.backgroundColor='white'"
                        onmouseout="this.style.backgroundColor='#F5FAFE';">
                        <td align="center">${vs.count}</td>
                        <td align="center">${rule.name}</td>
                        <td align="center">${rule.type == 1 ? '满减' : '打折'}</td>
                        <td align="center">
                            <c:choose>
                                <c:when test="${rule.type == 1}">¥${rule.discount_value}</c:when>
                                <c:otherwise>${rule.discount_value}折</c:otherwise>
                            </c:choose>
                        </td>
                        <td align="center">¥${rule.min_purchase}</td>
                        <td align="center">
                            <c:choose>
                                <c:when test="${empty rule.category_id}">全部分类</c:when>
                                <c:otherwise>
                                    <c:forEach items="${categoryList}" var="cat">
                                        <c:if test="${cat.cid == rule.category_id}">${cat.cname}</c:if>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td align="center"><fmt:formatDate value="${rule.start_date}" pattern="yyyy-MM-dd"/></td>
                        <td align="center"><fmt:formatDate value="${rule.end_date}" pattern="yyyy-MM-dd"/></td>
                        <td align="center">${rule.enabled == 1 ? '启用' : '禁用'}</td>
                        <td align="center">
                            <a href="${pageContext.request.contextPath}/adminUpdateDiscountUI?ruleId=${rule.rule_id}">
                                <img src="${pageContext.request.contextPath}/images/i_edit.gif" border="0" style="CURSOR:hand">
                            </a>
                        </td>
                        <td align="center">
                            <a href="javascript:void(0);" onclick="delDiscount('${rule.rule_id}')">
                                <img src="${pageContext.request.contextPath}/images/i_del.gif" width="16" height="16" border="0" style="CURSOR:hand">
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </td>
    </tr>
    </TBODY>
</table>
</body>
</HTML>
