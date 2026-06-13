<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<HTML>
<HEAD>
    <meta http-equiv="Content-Language" content="zh-cn">
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <LINK href="${pageContext.request.contextPath}/css/Style1.css" type="text/css" rel="stylesheet">
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
    <script type="text/javascript">
        $(function(){
            $("#type option[value='${rule.type}']").prop("selected", true);
            $("#category_id option[value='${rule.category_id}']").prop("selected", true);
            $("#enabled option[value='${rule.enabled}']").prop("selected", true);
        });
    </script>
</HEAD>

<body>
<form id="userAction_save_do" name="Form1" action="${pageContext.request.contextPath}/adminUpdateDiscount" method="post">
    <input type="hidden" name="rule_id" value="${rule.rule_id}"/>
    &nbsp;
    <table cellSpacing="1" cellPadding="5" width="100%" align="center" bgColor="#eeeeee" style="border: 1px solid #8ba7e3" border="0">
        <tr>
            <td class="ta_01" align="center" bgColor="#afd1f3" colSpan="4" height="26">
                <strong>编辑折扣规则</strong>
            </td>
        </tr>

        <tr>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                规则名称：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <input type="text" name="name" value="${rule.name}" class="bg"/>
            </td>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                规则类型：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <select name="type" id="type">
                    <option value="1">满减</option>
                    <option value="2">打折</option>
                </select>
            </td>
        </tr>
        <tr>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                折扣值：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <input type="text" name="discount_value" value="${rule.discount_value}" class="bg"/>
                <span style="color:gray;">满减填金额(如50)，打折填折扣率(如0.8)</span>
            </td>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                最低消费：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <input type="text" name="min_purchase" value="${rule.min_purchase}" class="bg"/>
            </td>
        </tr>
        <tr>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                适用分类：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <select name="category_id" id="category_id">
                    <option value="">全部分类</option>
                    <c:forEach items="${categoryList}" var="category">
                        <option value="${category.cid}">${category.cname}</option>
                    </c:forEach>
                </select>
            </td>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                是否启用：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <select name="enabled" id="enabled">
                    <option value="1">启用</option>
                    <option value="0">禁用</option>
                </select>
            </td>
        </tr>
        <tr>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                开始时间：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <input type="text" name="start_date" class="bg" value="<fmt:formatDate value='${rule.start_date}' pattern='yyyy-MM-dd HH:mm:ss'/>"/>
            </td>
            <td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
                结束时间：
            </td>
            <td class="ta_01" bgColor="#ffffff">
                <input type="text" name="end_date" class="bg" value="<fmt:formatDate value='${rule.end_date}' pattern='yyyy-MM-dd HH:mm:ss'/>"/>
            </td>
        </tr>
        <tr>
            <td class="ta_01" style="WIDTH: 100%" align="center" bgColor="#f5fafe" colSpan="4">
                <button type="submit" value="确定" class="button_ok">
                    确定
                </button>

                <FONT face="宋体">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</FONT>
                <button type="reset" value="重置" class="button_cancel">&#37325;&#32622;</button>

                <FONT face="宋体">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</FONT>
                <INPUT class="button_ok" type="button" onclick="history.go(-1)" value="返回"/>
                <span id="Label1"></span>
            </td>
        </tr>
    </table>
</form>
</body>
</HTML>
