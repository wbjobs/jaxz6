-- 折扣规则表
CREATE TABLE discount_rule (
    rule_id        VARCHAR(32)   NOT NULL PRIMARY KEY,
    name           VARCHAR(100)  DEFAULT NULL,
    type           INT           DEFAULT NULL,
    discount_value DOUBLE        DEFAULT NULL,
    min_purchase   DOUBLE        DEFAULT NULL,
    category_id    VARCHAR(32)   DEFAULT NULL,
    start_date     DATETIME      DEFAULT NULL,
    end_date       DATETIME      DEFAULT NULL,
    enabled        INT           DEFAULT 1
);

-- 订单表增加折扣相关字段
ALTER TABLE orders ADD COLUMN original_total   DOUBLE      DEFAULT NULL;
ALTER TABLE orders ADD COLUMN discount_amount  DOUBLE      DEFAULT NULL;
ALTER TABLE orders ADD COLUMN discount_rule_id VARCHAR(32) DEFAULT NULL;
