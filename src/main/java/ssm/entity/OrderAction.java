package ssm.entity;

/**
 * 后台订单操作动词 -> 状态机的一条边 (fromState -> toState)。
 * 每条边都必须是 {@link OrderStatus} 中声明的合法流转。
 */
public enum OrderAction {
    PAY("pay", 0, 1),
    SHIP("ship", 1, 2),
    RECEIVE("receive", 2, 3),
    COMPLETE("complete", 3, 4),
    CANCEL("cancel", 0, 5),
    REFUND("refund", 1, 6);

    private final String key;
    private final int fromState;
    private final int toState;

    OrderAction(String key, int fromState, int toState) {
        this.key = key;
        this.fromState = fromState;
        this.toState = toState;
    }

    public String getKey() {
        return key;
    }

    public int getFromState() {
        return fromState;
    }

    public int getToState() {
        return toState;
    }

    public static OrderAction fromKey(String key) {
        if (key == null) {
            return null;
        }
        for (OrderAction a : values()) {
            if (a.key.equals(key)) {
                return a;
            }
        }
        return null;
    }
}
