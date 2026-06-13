-- 收货地址表
CREATE TABLE address (
    aid VARCHAR(32) PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    telephone VARCHAR(20) NOT NULL,
    address VARCHAR(100) NOT NULL,
    is_default INT DEFAULT 0,
    uid VARCHAR(32) NOT NULL,
    FOREIGN KEY (uid) REFERENCES user(uid)
);
