<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<HTML>
<HEAD>
<meta http-equiv="Content-Language" content="zh-cn">
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link href="${pageContext.request.contextPath}/css/Style1.css"
	rel="stylesheet" type="text/css" />
<script language="javascript" src="${pageContext.request.contextPath}/js/public.js"></script>
<script language="javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
<script type="text/javascript">
			function addDiscount(){
				window.location.href = "${pageContext.request.contextPath}/adminAddDiscountUI";
			}

			function delDiscount(did){
				var isDel = confirm("您确认要删除该折扣规则吗？");
				if(isDel){
					location.href = "${pageContext.request.contextPath}/adminDelDiscount?did="+did;
				}
			}
		</script>
</HEAD>
<body>
	<br>
	<table style="margin-top:10px" cellSpacing="1" cellPadding="0" width="100%" align="center"
		bgColor="#f5fafe" border="0">
		<TBODY>
			<tr>
				<td class="ta_01" align="center" bgColor="#afd1f3"><strong>折扣规则列表</strong>
				</TD>
			</tr>
			<tr>
				<td class="ta_01" align="right">
					<button type="button" id="add" name="add" value="添加"
						class="button_add" onclick="addDiscount()">
						添加</button>
				</td>
			</tr>
			<tr>
				<td class="ta_01" align="center" bgColor="#f5fafe">
					<table cellspacing="0" cellpadding="1" rules="all"
						bordercolor="gray" border="1" id="DataGrid1"
						style="BORDER-RIGHT: gray 1px solid; BORDER-TOP: gray 1px solid; BORDER-LEFT: gray 1px solid; WIDTH: 100%; WORD-BREAK: break-all; BORDER-BOTTOM: gray 1px solid; BORDER-COLLAPSE: collapse; BACKGROUND-COLOR: #f5fafe; WORD-WRAP: break-word">
						<tr
							style="FONT-WEIGHT: bold; FONT-SIZE: 12pt; HEIGHT: 25px; BACKGROUND-COLOR: #afd1f3">
							<td align="center" width="6%">序号</td>
							<td align="center" width="16%">规则名称</td>
							<td align="center" width="8%">类型</td>
							<td align="center" width="12%">适用分类</td>
							<td align="center" width="10%">门槛金额</td>
							<td align="center" width="14%">折扣值</td>
							<td align="center" width="18%">有效期</td>
							<td align="center" width="8%">状态</td>
							<td width="5%" align="center">编辑</td>
							<td width="5%" align="center">删除</td>
						</tr>

						<c:forEach items="${discountList}" var="rule" varStatus="vs">
							<tr onmouseover="this.style.backgroundColor = 'white'"
								onmouseout="this.style.backgroundColor = '#F5FAFE';">
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${vs.count}</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${rule.dname}</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${rule.dtype==1?"满减":"打折"}</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${empty rule.cname?"全场":rule.cname}</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${rule.threshold}</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">
									<c:choose>
										<c:when test="${rule.dtype==1}">减 ${rule.dvalue} 元</c:when>
										<c:otherwise>${rule.dvalue} (折扣率)</c:otherwise>
									</c:choose>
								</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${rule.startTime} ~ ${rule.endTime}</td>
								<td style="CURSOR: hand; HEIGHT: 22px" align="center">${rule.dstate==1?"启用":"停用"}</td>
								<td align="center" style="HEIGHT: 22px"><a
									href="${pageContext.request.contextPath}/adminUpdateDiscountUI?did=${rule.did}">
										<img src="${pageContext.request.contextPath}/images/i_edit.gif"
										border="0" style="CURSOR: hand">
								</a></td>
								<td align="center" style="HEIGHT: 22px">
									<a href="javascript:void(0);" onclick="delDiscount('${rule.did}')">
										<img src="${pageContext.request.contextPath}/images/i_del.gif"
										width="16" height="16" border="0" style="CURSOR: hand">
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
