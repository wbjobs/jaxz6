-- 折扣/促销系统所需的数据库改动
-- 注意: 本项目数据库由人工维护, 此文件仅作留档, 不会被程序自动执行。
-- 在你的 MYSQL 库里手动执行下面的语句即可。

-- 1) 新增折扣规则表
CREATE TABLE discount_rule (
  did       VARCHAR(32) NOT NULL,        -- 主键(UUID)
  dname     VARCHAR(50),                 -- 规则名称
  dtype     INT,                         -- 1=满减, 2=打折
  cid       VARCHAR(32),                 -- 适用分类; NULL/'' = 全场
  threshold DOUBLE,                      -- 门槛/起用金额: 基数 >= threshold 才生效
  dvalue    DOUBLE,                      -- 满减=减的金额; 打折=折扣率(0.8 表示 8 折)
  starttime VARCHAR(10),                 -- 有效期开始 'yyyy-MM-dd'
  endtime   VARCHAR(10),                 -- 有效期结束 'yyyy-MM-dd'
  dstate    INT,                         -- 1=启用, 0=停用
  PRIMARY KEY (did)
);

-- 2) orders 表末尾追加两列(列位置不变, 兼容现有按列顺序写死的 insert)
ALTER TABLE orders
  ADD COLUMN originaltotal DOUBLE,       -- 折前原价
  ADD COLUMN discount      DOUBLE;       -- 优惠金额
