<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<HTML>
	<HEAD>
		<meta http-equiv="Content-Language" content="zh-cn">
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<LINK href="${pageContext.request.contextPath}/css/Style1.css" type="text/css" rel="stylesheet">
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
		<script type="text/javascript">
			$(function(){
				//回显下拉选中项
				$("#dtype option[value='${rule.dtype}']").prop("selected",true);
				$("#cid option[value='${rule.cid}']").prop("selected",true);
				$("#dstate option[value='${rule.dstate}']").prop("selected",true);
			});
		</script>
	</HEAD>

	<body>
		<form id="Form1" name="Form1" action="${pageContext.request.contextPath}/adminUpdateDiscount" method="post">

			<input type="hidden" name="did" value="${rule.did}">

			<table cellSpacing="1" cellPadding="5" width="100%" align="center" bgColor="#eeeeee" style="border: 1px solid #8ba7e3" border="0">
				<tr>
					<td class="ta_01" align="center" bgColor="#afd1f3" colSpan="4" height="26">
						<strong><STRONG>编辑折扣规则</STRONG></strong>
					</td>
				</tr>

				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">规则名称：</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="dname" value="${rule.dname}" class="bg"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">折扣类型：</td>
					<td class="ta_01" bgColor="#ffffff">
						<select id="dtype" name="dtype">
							<option value="1">满减</option>
							<option value="2">打折</option>
						</select>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">适用分类：</td>
					<td class="ta_01" bgColor="#ffffff">
						<select id="cid" name="cid">
							<option value="">全场</option>
							<c:forEach items="${categoryList}" var="category">
								<option value="${category.cid}">${category.cname}</option>
							</c:forEach>
						</select>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">状态：</td>
					<td class="ta_01" bgColor="#ffffff">
						<select id="dstate" name="dstate">
							<option value="1">启用</option>
							<option value="0">停用</option>
						</select>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">门槛金额：</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="threshold" value="${rule.threshold}" class="bg"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">折扣值：</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="dvalue" value="${rule.dvalue}" class="bg"/>
						<font color="#999999">满减填减免金额；打折填折扣率(0.8 表示 8 折)</font>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">有效期开始：</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="date" name="starttime" value="${rule.startTime}"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">有效期结束：</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="date" name="endtime" value="${rule.endTime}"/>
					</td>
				</tr>
				<tr>
					<td class="ta_01" style="WIDTH: 100%" align="center" bgColor="#f5fafe" colSpan="4">
						<button type="submit" value="确定" class="button_ok">确定</button>
						<FONT face="宋体">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</FONT>
						<button type="reset" value="重置" class="button_cancel">重置</button>
						<FONT face="宋体">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</FONT>
						<INPUT class="button_ok" type="button" onclick="history.go(-1)" value="返回"/>
					</td>
				</tr>
			</table>
		</form>
	</body>
</HTML>
