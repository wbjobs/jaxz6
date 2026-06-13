-- 商品多图表：每个商品可有多张图片，支持排序与主图标记。
-- 与现有库风格一致：不设硬外键（现存表之间也仅靠 join），id/pid 用 varchar(64) 避免 UUID 截断。
CREATE TABLE IF NOT EXISTS `product_image` (
  `id`         VARCHAR(64)  NOT NULL,            -- UUID, 主键
  `pid`        VARCHAR(64)  NOT NULL,            -- 关联 product.pid
  `image_path` VARCHAR(255) DEFAULT NULL,        -- 形如 upload/xxx.jpg
  `sort_no`    INT(11)      DEFAULT 0,           -- 排序号，升序
  `is_main`    INT(11)      DEFAULT 0,           -- 1=主图, 0=否（沿用 is_hot 的 int 标志风格）
  PRIMARY KEY (`id`),
  KEY `idx_product_image_pid` (`pid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 可选的一次性回填（默认注释掉，避免意外写数据）：
-- 给已有 pimage 的商品各建一条主图行，使老商品也进入图库。
-- 不执行也没关系：没有 product_image 行的商品会自动 fallback 到 product.pimage。
-- INSERT INTO product_image (id, pid, image_path, sort_no, is_main)
-- SELECT UUID(), pid, pimage, 0, 1 FROM product WHERE pimage IS NOT NULL AND pimage <> '';
