<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<HTML>
	<HEAD>
		<meta http-equiv="Content-Language" content="zh-cn">
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<LINK href="${pageContext.request.contextPath}/css/Style1.css" type="text/css" rel="stylesheet">
		
		<!-- 引入jquery -->
		<script type="text/javascript" src="${pageContext.request.contextPath }/js/jquery-1.11.3.min.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath }/js/Sortable.min.js"></script>
		
		<script type="text/javascript">
		
			//jquery代码！！！！
			$(function(){
				//获得当前回显的product的cid
				$("#cid option[value='${product.cid }']").prop("selected",true);
				//是否热门
				$("#is_hot option[value='${product.is_hot }']").prop("selected",true);
			});
		
		
			<%--//页面加载完毕后 确定那个option被选中--%>
			 <%--window.onload = function(){--%>
				<%--//获得当前回显的product的cid--%>
				<%--var cid = "${product.cid }";--%>
				<%--//获得所有的<select name="cid">下的option--%>
				<%--var options = document.getElementById("cid").getElementsByTagName("option");--%>
				<%--//比较每一个option的value与cid--%>
				<%--for(var i=0;i<options.length;i++){--%>
					<%--if(cid==options[i].value){--%>
						<%--options[i].selected = true;--%>
					<%--}--%>
				<%--}--%>
			<%--} --%>
			
			
			
		</script>
		
		
	</HEAD>
	
	<body>
		<!--  -->
		<form id="userAction_save_do" name="Form1" action="${pageContext.request.contextPath}/adminUpdateProduct" method="post">
			
			<input type="hidden" name="pid" value="${product.pid }">
			
			<table cellSpacing="1" cellPadding="5" width="100%" align="center" bgColor="#eeeeee" style="border: 1px solid #8ba7e3" border="0">
				<tr>
					<td class="ta_01" align="center" bgColor="#afd1f3" colSpan="4"
						height="26">
						<strong><STRONG>编辑商品</STRONG>
						</strong>
					</td>
				</tr>

				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商品名称：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="pname" value="${product.pname }" id="userAction_save_do_logonName" class="bg"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						是否热门：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						
						<select id="is_hot" name="is_hot">
							<option value="1">是</option>
							<option value="0">否</option>
						</select>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						市场价格：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="market_price" value="${product.market_price }" id="userAction_save_do_logonName" class="bg"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商城价格：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="shop_price" value="${product.shop_price }" id="userAction_save_do_logonName" class="bg"/>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商品图片：
					</td>
					<td class="ta_01" bgColor="#ffffff" colspan="3">
						<div>
							<input type="file" id="imgFile" />
							<input type="button" value="上传图片" onclick="uploadImg()" class="button_ok"/>
							<span id="imgTip" style="color:#999;margin-left:8px;"></span>
						</div>
						<ul id="imgList" style="list-style:none;padding:0;margin:10px 0 0 0;overflow:hidden;"></ul>
						<div style="color:#999;font-size:12px;">提示：拖动缩略图可调整顺序，点“设为主图”指定主图。</div>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						所属分类：
					</td>
					<td class="ta_01" bgColor="#ffffff" colspan="3">
						<select id="cid" name="cid">
							<c:forEach items="${categoryList }" var="category">
								<option value="${category.cid }">${category.cname }</option>
							</c:forEach>
						</select>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商品描述：
					</td>
					<td class="ta_01" bgColor="#ffffff" colspan="3">
						<textarea name="pdesc" rows="5" cols="30">${product.pdesc }</textarea>
					</td>
				</tr>
				<tr>
					<td class="ta_01" style="WIDTH: 100%" align="center"
						bgColor="#f5fafe" colSpan="4">
						<button type="submit" id="userAction_save_do_submit" value="确定" class="button_ok">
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

		<script type="text/javascript">
			var ctx = "${pageContext.request.contextPath}";
			var pid = "${product.pid}";
			var sortable = null;

			// 加载并渲染图片列表
			function loadImages() {
				$.getJSON(ctx + "/admin/productImages?pid=" + encodeURIComponent(pid), function (list) {
					renderImages(list);
				});
			}

			function renderImages(list) {
				var html = "";
				for (var i = 0; i < list.length; i++) {
					var img = list[i];
					var isMain = img.isMain == 1;
					var border = isMain ? "2px solid #ef0101" : "2px solid #ccc";
					html += '<li class="img-item" data-id="' + img.id + '"'
						+ ' style="float:left;position:relative;width:96px;margin:0 8px 8px 0;padding:3px;border:' + border + ';text-align:center;cursor:move;background:#fff;">';
					html += '<img src="' + ctx + '/' + img.imagePath + '" style="width:84px;height:84px;object-fit:cover;display:block;margin:0 auto;">';
					if (isMain) {
						html += '<span style="position:absolute;top:0;left:0;background:#ef0101;color:#fff;font-size:12px;padding:0 4px;">主图</span>';
					}
					html += '<div style="margin-top:3px;font-size:12px;">';
					if (!isMain) {
						html += '<a href="javascript:void(0);" onclick="setMain(\'' + img.id + '\')">设为主图</a> ';
					}
					html += '<a href="javascript:void(0);" onclick="delImg(\'' + img.id + '\')" style="color:#999;">删除</a>';
					html += '</div></li>';
				}
				$("#imgList").html(html);
				initSortable();
			}

			// 初始化拖拽排序（每次重渲染后重建，避免实例叠加）
			function initSortable() {
				var el = document.getElementById("imgList");
				if (sortable) { sortable.destroy(); sortable = null; }
				sortable = Sortable.create(el, {
					animation: 150,
					onEnd: saveOrder
				});
			}

			function saveOrder() {
				var ids = [];
				$("#imgList .img-item").each(function () {
					ids.push($(this).data("id"));
				});
				$.post(ctx + "/admin/reorderProductImages", { pid: pid, ids: ids.join(",") });
			}

			function uploadImg() {
				var fileInput = document.getElementById("imgFile");
				if (!fileInput.files || fileInput.files.length === 0) {
					alert("请先选择图片");
					return;
				}
				var fd = new FormData();
				fd.append("pid", pid);
				fd.append("file", fileInput.files[0]);
				$("#imgTip").text("上传中...");
				$.ajax({
					url: ctx + "/admin/uploadProductImage",
					type: "POST",
					data: fd,
					processData: false,
					contentType: false,
					dataType: "json",
					success: function (res) {
						if (res && res.success) {
							$("#imgTip").text("上传成功");
							fileInput.value = "";
							loadImages();
						} else {
							$("#imgTip").text("上传失败：" + (res ? res.msg : ""));
						}
					},
					error: function () {
						$("#imgTip").text("上传失败");
					}
				});
			}

			function setMain(id) {
				$.post(ctx + "/admin/setMainProductImage", { id: id }, function () {
					loadImages();
				}, "json");
			}

			function delImg(id) {
				if (!confirm("确认删除这张图片？")) return;
				$.post(ctx + "/admin/deleteProductImage", { id: id }, function () {
					loadImages();
				}, "json");
			}

			$(function () {
				loadImages();
			});
		</script>
	</body>
</HTML>