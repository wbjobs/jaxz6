package ssm.vo;

/**
 * 订单状态流转操作的返回结果（单条 / 批量通用）。
 */
public class TransitionResult {
    private boolean success;
    private int total;    // 本次请求选中的订单数
    private int updated;  // 实际成功流转的订单数
    private int skipped;  // 因状态不满足被跳过的订单数
    private String message;

    public TransitionResult() {
    }

    public TransitionResult(boolean success, int total, int updated, String message) {
        this.success = success;
        this.total = total;
        this.updated = updated;
        this.skipped = total - updated;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getUpdated() {
        return updated;
    }

    public void setUpdated(int updated) {
        this.updated = updated;
    }

    public int getSkipped() {
        return skipped;
    }

    public void setSkipped(int skipped) {
        this.skipped = skipped;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
