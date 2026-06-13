package ssm.entity;

import java.io.Serializable;

public class ProductImage implements Serializable {

    /*`id` varchar(64) NOT NULL,
      `pid` varchar(64) NOT NULL,
      `image_path` varchar(255) DEFAULT NULL,
      `sort_no` int(11) DEFAULT 0,
      `is_main` int(11) DEFAULT 0*/

    private String id;
    private String pid;
    private String imagePath;
    private int sortNo;
    private int isMain;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getPid() {
        return pid;
    }
    public void setPid(String pid) {
        this.pid = pid;
    }
    public String getImagePath() {
        return imagePath;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    public int getSortNo() {
        return sortNo;
    }
    public void setSortNo(int sortNo) {
        this.sortNo = sortNo;
    }
    public int getIsMain() {
        return isMain;
    }
    public void setIsMain(int isMain) {
        this.isMain = isMain;
    }

    @Override
    public String toString() {
        return "ProductImage{" +
                "id='" + id + '\'' +
                ", pid='" + pid + '\'' +
                ", imagePath='" + imagePath + '\'' +
                ", sortNo=" + sortNo +
                ", isMain=" + isMain +
                '}';
    }
}
