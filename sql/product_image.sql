-- 商品多图表
CREATE TABLE product_image (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pid VARCHAR(32) NOT NULL COMMENT '商品ID，关联product表',
    image_path VARCHAR(200) NOT NULL COMMENT '图片路径',
    sort_order INT DEFAULT 0 COMMENT '排序序号，越小越靠前',
    is_primary INT DEFAULT 0 COMMENT '是否主图：1=主图，0=非主图',
    FOREIGN KEY (pid) REFERENCES product(pid) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='商品图片表';
