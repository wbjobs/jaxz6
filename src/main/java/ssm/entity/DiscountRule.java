package ssm.entity;

import java.io.Serializable;

public class DiscountRule implements Serializable {

    /*`did` varchar(32) NOT NULL,
      `dname` varchar(50) DEFAULT NULL,
      `dtype` int(11) DEFAULT NULL,        -- 1=满减, 2=打折
      `cid` varchar(32) DEFAULT NULL,      -- 适用分类; NULL/'' = 全场
      `threshold` double DEFAULT NULL,     -- 门槛/起用金额: 基数 >= threshold 才生效
      `dvalue` double DEFAULT NULL,        -- 满减=减的金额; 打折=折扣率(0.8 表示 8 折)
      `starttime` varchar(10) DEFAULT NULL,
      `endtime` varchar(10) DEFAULT NULL,
      `dstate` int(11) DEFAULT NULL*/      // 1=启用, 0=停用

    private String did;
    private String dname;
    private int dtype;
    private String cid;
    private double threshold;
    private double dvalue;
    private String startTime;
    private String endTime;
    private int dstate;

    // 展示用: 列表查询 join category 回显分类名, 其它查询为 null
    private String cname;

    public String getDid() {
        return did;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public int getDtype() {
        return dtype;
    }

    public void setDtype(int dtype) {
        this.dtype = dtype;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getDvalue() {
        return dvalue;
    }

    public void setDvalue(double dvalue) {
        this.dvalue = dvalue;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getDstate() {
        return dstate;
    }

    public void setDstate(int dstate) {
        this.dstate = dstate;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    @Override
    public String toString() {
        return "DiscountRule{" +
                "did='" + did + '\'' +
                ", dname='" + dname + '\'' +
                ", dtype=" + dtype +
                ", cid='" + cid + '\'' +
                ", threshold=" + threshold +
                ", dvalue=" + dvalue +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", dstate=" + dstate +
                '}';
    }
}
