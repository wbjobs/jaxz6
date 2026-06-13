<%@ page language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<HTML>
	<HEAD>
		<meta http-equiv="Content-Language" content="zh-cn">
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<LINK href="${pageContext.request.contextPath}/css/Style1.css" type="text/css" rel="stylesheet">
		<link href="${pageContext.request.contextPath}/css/product-image.css" type="text/css" rel="stylesheet">

		<script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-1.11.3.min.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/SimpleSortable.js"></script>

		<script type="text/javascript">

			$(function(){
				//获得当前回显的product的cid
				$("#cid option[value='${product.cid }']").prop("selected",true);
				//是否热门
				$("#is_hot option[value='${product.is_hot }']").prop("selected",true);

				// 初始化拖拽排序
				window.sortable = new SimpleSortable({
					el: '#imagePreviewList',
					onSort: function(){
						updatePrimaryBadge();
						updateKeepImageIds();
					}
				});

				// 多图片上传预览
				var imageCounter = 1000;
				$("#uploadFiles").on("change", function(){
					var files = this.files;
					for(var i=0; i<files.length; i++){
						var file = files[i];
						if(!file.type.match('image.*')) continue;
						var reader = new FileReader();
						reader.onload = (function(f){
							return function(e){
								imageCounter++;
								var html = '<li class="image-preview-item" data-id="new_'+imageCounter+'">'
									+ '<img src="'+e.target.result+'" alt="预览">'
									+ '<span class="primary-badge" style="display:none;">主图</span>'
									+ '<button type="button" class="delete-btn" onclick="removeImage(this)">&times;</button>'
									+ '<span class="sort-handle">拖拽</span>'
									+ '</li>';
								$("#imagePreviewList").append(html);
								updatePrimaryBadge();
								if(window.sortable) window.sortable.refresh();
							};
						})(file);
						reader.readAsDataURL(file);
					}
					this.value = '';
				});
			});

			// 移除图片
			function removeImage(btn){
				var $item = $(btn).closest('.image-preview-item');
				var imageId = $item.attr('data-id');

				// 如果是已有图片（数字ID），通过AJAX删除
				if(imageId && !isNaN(imageId) && imageId.indexOf('new_') !== 0){
					$.post("${pageContext.request.contextPath}/adminDeleteImage",
						{ id: imageId },
						function(data){
							if(data.success){
								$item.remove();
								updatePrimaryBadge();
								updateKeepImageIds();
							} else {
								alert("删除失败：" + data.error);
							}
						},
						"json"
					);
				} else {
					// 新添加的图片，直接移除DOM
					$item.remove();
					updatePrimaryBadge();
					updateKeepImageIds();
				}
			}

			// 更新主图标记（第一张为主图）
			function updatePrimaryBadge(){
				$(".image-preview-item .primary-badge").hide();
				$(".image-preview-item").removeClass("primary-image");
				var first = $(".image-preview-item:first");
				if(first.length > 0){
					first.find(".primary-badge").show();
					first.addClass("primary-image");
				}
			}

			// 更新保留的图片ID隐藏字段
			function updateKeepImageIds(){
				var ids = [];
				$(".image-preview-item").each(function(){
					var id = $(this).attr('data-id');
					if(id && !isNaN(id) && id.indexOf('new_') !== 0){
						ids.push(id);
					}
				});
				$("#keepImageIds").val(ids.join(","));
			}
		</script>


	</HEAD>

	<body>
		<!--  -->
		<form id="userAction_save_do" name="Form1" action="${pageContext.request.contextPath}/adminUpdateProduct" method="post" enctype="multipart/form-data">

			<input type="hidden" name="pid" value="${product.pid }">
			<input type="hidden" id="keepImageIds" name="keepImageIds" value="">
			<input type="hidden" name="pimage" value="${product.pimage }">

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
						<input type="file" id="uploadFiles" name="uploads" multiple="multiple" accept="image/*" />
						<div class="image-upload-area">
							<ul id="imagePreviewList" class="image-preview-list">
								<%-- 回显已有图片 --%>
								<c:choose>
									<c:when test="${not empty productImageList}">
										<c:forEach items="${productImageList}" var="img" varStatus="status">
											<li class="image-preview-item ${img.is_primary == 1 ? 'primary-image' : ''}"
												data-id="${img.id}">
												<img src="${pageContext.request.contextPath}/${img.image_path}" alt="商品图片">
												<span class="primary-badge" ${img.is_primary == 1 ? '' : 'style="display:none;"'}>主图</span>
												<button type="button" class="delete-btn" onclick="removeImage(this)">&times;</button>
												<span class="sort-handle">拖拽</span>
											</li>
										</c:forEach>
									</c:when>
									<c:otherwise>
										<%-- fallback: 使用pimage字段 --%>
										<c:if test="${not empty product.pimage}">
											<li class="image-preview-item primary-image" data-id="old_pimage">
												<img src="${pageContext.request.contextPath}/${product.pimage}" alt="商品图片">
												<span class="primary-badge">主图</span>
												<button type="button" class="delete-btn" onclick="removeImage(this)">&times;</button>
												<span class="sort-handle">拖拽</span>
											</li>
										</c:if>
									</c:otherwise>
								</c:choose>
							</ul>
						</div>
						<div style="color:#999;font-size:12px;margin-top:3px;">支持选择多张图片，拖拽排序，第一张为主图</div>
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
	</body>
</HTML>
