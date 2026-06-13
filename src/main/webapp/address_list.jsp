<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>地址管理</title>
<link rel="stylesheet" href="css/bootstrap.min.css" type="text/css" />
<script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
<script src="js/bootstrap.min.js" type="text/javascript"></script>
<link rel="stylesheet" href="css/style.css" type="text/css" />
<style>
body {
    margin-top: 20px;
    margin: 0 auto;
}
.address-card {
    border: 1px solid #ddd;
    border-radius: 5px;
    padding: 15px;
    margin-bottom: 15px;
    background: #fff;
}
.address-card .default-badge {
    color: #ff6600;
    font-weight: bold;
}
.address-card .btn-group {
    margin-top: 10px;
}
</style>
</head>
<body>

    <!-- 引入header.jsp -->
    <jsp:include page="/header.jsp"></jsp:include>

    <div class="container">
        <div class="row">
            <div style="margin: 0 auto; margin-top: 10px; width: 950px;">
                <h3>地址管理</h3>

                <!-- 错误提示 -->
                <c:if test="${!empty addError}">
                    <div class="alert alert-danger">${addError}</div>
                </c:if>
                <c:if test="${!empty updateError}">
                    <div class="alert alert-danger">${updateError}</div>
                </c:if>

                <!-- 地址列表 -->
                <c:if test="${empty addressList}">
                    <div class="alert alert-info">暂无收货地址，请添加。</div>
                </c:if>

                <c:forEach items="${addressList}" var="addr">
                    <div class="address-card">
                        <div class="row">
                            <div class="col-md-8">
                                <strong>${addr.name}</strong>&nbsp;&nbsp;
                                <span>${addr.telephone}</span>
                                <c:if test="${addr.is_default == 1}">
                                    <span class="default-badge">[默认地址]</span>
                                </c:if>
                                <br/>
                                <span>${addr.address}</span>
                            </div>
                            <div class="col-md-4" style="text-align: right;">
                                <div class="btn-group">
                                    <c:if test="${addr.is_default != 1}">
                                        <a href="${pageContext.request.contextPath}/address/setDefault?aid=${addr.aid}" class="btn btn-default btn-sm">设为默认</a>
                                    </c:if>
                                    <button class="btn btn-info btn-sm" onclick="editAddress('${addr.aid}', '${addr.name}', '${addr.telephone}', '${addr.address}')">编辑</button>
                                    <a href="javascript:void(0);" onclick="deleteAddress('${addr.aid}')" class="btn btn-danger btn-sm">删除</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>

                <hr/>

                <!-- 新增地址表单 -->
                <h4>新增收货地址</h4>
                <form class="form-horizontal" action="${pageContext.request.contextPath}/address/add" method="post" style="margin-top: 15px;">
                    <div class="form-group">
                        <label class="col-sm-2 control-label">收货人</label>
                        <div class="col-sm-6">
                            <input type="text" class="form-control" name="name" placeholder="请输入收货人姓名" required>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">手机号</label>
                        <div class="col-sm-6">
                            <input type="text" class="form-control" name="telephone" placeholder="请输入手机号" required maxlength="11">
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">详细地址</label>
                        <div class="col-sm-6">
                            <input type="text" class="form-control" name="address" placeholder="请输入详细地址" required>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">设为默认</label>
                        <div class="col-sm-6">
                            <input type="checkbox" name="isDefault" value="1">
                        </div>
                    </div>
                    <div class="form-group">
                        <div class="col-sm-offset-2 col-sm-6">
                            <input type="submit" class="btn btn-primary" value="添加地址">
                        </div>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- 编辑地址模态框 -->
    <div class="modal fade" id="editModal" tabindex="-1" role="dialog">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <button type="button" class="close" data-dismiss="modal"><span>&times;</span></button>
                    <h4 class="modal-title">编辑收货地址</h4>
                </div>
                <form action="${pageContext.request.contextPath}/address/update" method="post">
                    <input type="hidden" name="aid" id="editAid">
                    <div class="modal-body">
                        <div class="form-group">
                            <label>收货人</label>
                            <input type="text" class="form-control" name="name" id="editName" required>
                        </div>
                        <div class="form-group">
                            <label>手机号</label>
                            <input type="text" class="form-control" name="telephone" id="editTelephone" required maxlength="11">
                        </div>
                        <div class="form-group">
                            <label>详细地址</label>
                            <input type="text" class="form-control" name="address" id="editAddress" required>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-default" data-dismiss="modal">取消</button>
                        <button type="submit" class="btn btn-primary">保存</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script type="text/javascript">
        function editAddress(aid, name, telephone, address) {
            document.getElementById('editAid').value = aid;
            document.getElementById('editName').value = name;
            document.getElementById('editTelephone').value = telephone;
            document.getElementById('editAddress').value = address;
            $('#editModal').modal('show');
        }

        function deleteAddress(aid) {
            if (confirm("确定要删除该地址吗？")) {
                location.href = "${pageContext.request.contextPath}/address/delete?aid=" + aid;
            }
        }
    </script>

    <!-- 引入footer.jsp -->
    <jsp:include page="/footer.jsp"></jsp:include>

</body>
</html>
