package ssm.entity;

import java.io.Serializable;

public class ProductImage implements Serializable {

    private int id;
    private String pid;
    private String image_path;
    private int sort_order;
    private int is_primary;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getImage_path() {
        return image_path;
    }

    public void setImage_path(String image_path) {
        this.image_path = image_path;
    }

    public int getSort_order() {
        return sort_order;
    }

    public void setSort_order(int sort_order) {
        this.sort_order = sort_order;
    }

    public int getIs_primary() {
        return is_primary;
    }

    public void setIs_primary(int is_primary) {
        this.is_primary = is_primary;
    }

    @Override
    public String toString() {
        return "ProductImage{" +
                "id=" + id +
                ", pid='" + pid + '\'' +
                ", image_path='" + image_path + '\'' +
                ", sort_order=" + sort_order +
                ", is_primary=" + is_primary +
                '}';
    }
}
