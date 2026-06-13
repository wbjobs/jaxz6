package ssm.entity;

import java.io.Serializable;

public class Address implements Serializable {

    /*`aid` varchar(32) NOT NULL,
      `name` varchar(20) NOT NULL,
      `telephone` varchar(20) NOT NULL,
      `address` varchar(100) NOT NULL,
      `is_default` int(11) DEFAULT 0,
      `uid` varchar(32) NOT NULL*/

    private String aid;
    private String name;
    private String telephone;
    private String address;
    private int is_default;
    private String uid;

    public String getAid() {
        return aid;
    }

    public void setAid(String aid) {
        this.aid = aid;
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

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }
}
