package ssm.entity;

import java.io.Serializable;

public class Address implements Serializable {

    /*`aid` varchar(32) NOT NULL,
      `uid` varchar(32) DEFAULT NULL,
      `name` varchar(20) DEFAULT NULL,
      `telephone` varchar(20) DEFAULT NULL,
      `address` varchar(100) DEFAULT NULL,
      `is_default` int(11) DEFAULT 0,
      PRIMARY KEY (`aid`)*/

    private String aid;          // 地址id
    private String uid;          // 所属用户id
    private String name;         // 收货人姓名
    private String telephone;    // 收货人联系电话
    private String address;      // 详细收货地址
    private int is_default;      // 是否默认地址，1:是  0:否

    public String getAid() {
        return aid;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getIs_default() {
        return is_default;
    }

    public void setIs_default(int is_default) {
        this.is_default = is_default;
    }
}
