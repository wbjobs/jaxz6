package ssm.entity;

/**
 * 订单状态 + 状态机（单一事实源）。
 * 兼容历史含义：0=待支付(原"未付款")，1=已支付(原"已付款")。
 * 合法流转（标准电商规则）：
 *   待支付(0) -> 已支付(1) | 已取消(5)
 *   已支付(1) -> 已发货(2) | 已退款(6)
 *   已发货(2) -> 已收货(3)
 *   已收货(3) -> 已完成(4)
 *   已完成(4) / 已取消(5) / 已退款(6) 为终态，无出边。
 */
public enum OrderStatus {
    PENDING_PAYMENT(0, "待支付", 1, 5),
    PAID(1, "已支付", 2, 6),
    SHIPPED(2, "已发货", 3),
    RECEIVED(3, "已收货", 4),
    COMPLETED(4, "已完成"),
    CANCELLED(5, "已取消"),
    REFUNDED(6, "已退款");

    private final int code;
    private final String label;
    // 用 int 字面量保存下一跳，避免枚举常量相互引用导致的初始化问题
    private final int[] allowedNextCodes;

    OrderStatus(int code, String label, int... allowedNextCodes) {
        this.code = code;
        this.label = label;
        this.allowedNextCodes = allowedNextCodes;
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public static OrderStatus fromCode(int code) {
        for (OrderStatus s : values()) {
            if (s.code == code) {
                return s;
            }
        }
        return null;
    }

    /** 返回状态码对应的中文文案，未知状态返回"未知状态"。 */
    public static String labelOf(int code) {
        OrderStatus s = fromCode(code);
        return s == null ? "未知状态" : s.label;
    }

    /** 校验 from -> to 是否为合法流转。非法（含终态、未知状态）一律返回 false。 */
    public static boolean isValidTransition(int from, int to) {
        OrderStatus s = fromCode(from);
        if (s == null) {
            return false;
        }
        for (int next : s.allowedNextCodes) {
            if (next == to) {
                return true;
            }
        }
        return false;
    }
}
