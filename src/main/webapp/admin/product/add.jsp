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
                //使用Ajax实现查询分类
                $.post(
                    "${pageContext.request.contextPath}/categoryList",
                    function(data){
                        var content="";
                        for(var i=0; i<data.length; i++){
                            content += "<option value='"+ data[i].cid +"'>"+ data[i].cname+"</option>";
                        }
                        $("#cid").html(content);
                    },
                    "json"
                );

                // 多图片上传预览
                var imageCounter = 0;
                $("#uploadFiles").on("change", function(){
                    var files = this.files;
                    for(var i=0; i<files.length; i++){
                        var file = files[i];
                        if(!file.type.match('image.*')) continue;
                        var reader = new FileReader();
                        reader.onload = (function(f){
                            return function(e){
                                imageCounter++;
                                var html = '<li class="image-preview-item" data-temp-id="temp_'+imageCounter+'">'
                                    + '<img src="'+e.target.result+'" alt="预览">'
                                    + '<span class="primary-badge" style="display:none;">主图</span>'
                                    + '<button type="button" class="delete-btn" onclick="removeImage(this)">&times;</button>'
                                    + '<span class="sort-handle">拖拽</span>'
                                    + '<input type="hidden" name="tempImageName" value="'+f.name+'">'
                                    + '</li>';
                                $("#imagePreviewList").append(html);
                                updatePrimaryBadge();
                                // 刷新排序
                                if(window.sortable) window.sortable.refresh();
                            };
                        })(file);
                        reader.readAsDataURL(file);
                    }
                    // 清空input以便重新选择相同文件
                    this.value = '';
                });

                // 初始化拖拽排序
                window.sortable = new SimpleSortable({
                    el: '#imagePreviewList',
                    onSort: function(){
                        updatePrimaryBadge();
                    }
                });
            });

            // 移除图片
            function removeImage(btn){
                $(btn).closest('.image-preview-item').remove();
                updatePrimaryBadge();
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
        </script>
    </HEAD>

	<body>
		<form id="userAction_save_do" name="Form1" action="${pageContext.request.contextPath}/adminAddProduct" method="post" enctype="multipart/form-data">
			&nbsp;
			<table cellSpacing="1" cellPadding="5" width="100%" align="center" bgColor="#eeeeee" style="border: 1px solid #8ba7e3" border="0">
				<tr>
					<td class="ta_01" align="center" bgColor="#afd1f3" colSpan="4"
						height="26">
						<strong><STRONG>添加商品</STRONG>
						</strong>
					</td>
				</tr>

				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商品名称：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="pname" value="" id="userAction_save_do_logonName" class="bg"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						是否热门：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						<select name="is_hot">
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
						<input type="text" name="market_price" value="" id="userAction_save_do_logonName" class="bg"/>
					</td>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商城价格：
					</td>
					<td class="ta_01" bgColor="#ffffff">
						<input type="text" name="shop_price" value="" id="userAction_save_do_logonName" class="bg"/>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商品图片：
					</td>
					<td class="ta_01" bgColor="#ffffff" colspan="3">
						<input type="file" id="uploadFiles" name="uploads" multiple="multiple" accept="image/*" />
						<div class="image-upload-area">
							<ul id="imagePreviewList" class="image-preview-list"></ul>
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
						</select>
					</td>
				</tr>
				<tr>
					<td width="18%" align="center" bgColor="#f5fafe" class="ta_01">
						商品描述：
					</td>
					<td class="ta_01" bgColor="#ffffff" colspan="3">
						<textarea name="pdesc" rows="5" cols="30"></textarea>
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
