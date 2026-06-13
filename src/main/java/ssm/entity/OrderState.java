package ssm.entity;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Order lifecycle states and valid transitions.
 *
 * Flow: PENDING(0) -> PAID(1) -> SHIPPED(2) -> RECEIVED(3) -> COMPLETED(4)
 *         |              |
 *         v              v
 *     CANCELLED(5)   REFUNDED(6) -> PENDING(0)
 */
public enum OrderState {

    PENDING(0, "\u5f85\u652f\u4ed8"),
    PAID(1, "\u5df2\u652f\u4ed8"),
    SHIPPED(2, "\u5df2\u53d1\u8d27"),
    RECEIVED(3, "\u5df2\u6536\u8d27"),
    COMPLETED(4, "\u5df2\u5b8c\u6210"),
    CANCELLED(5, "\u5df2\u53d6\u6d88"),
    REFUNDED(6, "\u5df2\u9000\u6b3e");

    private final int code;
    private final String label;

    private static final Map<Integer, OrderState> LOOKUP = new HashMap<>();
    static {
        for (OrderState s : values()) {
            LOOKUP.put(s.code, s);
        }
    }

    OrderState(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public static OrderState fromCode(int code) {
        OrderState s = LOOKUP.get(code);
        if (s == null) {
            throw new IllegalArgumentException("Invalid order state code: " + code);
        }
        return s;
    }

    /**
     * Returns the set of states this state can legally transition to.
     */
    public Set<OrderState> allowedTransitions() {
        switch (this) {
            case PENDING:
                return EnumSet.of(PAID, CANCELLED);
            case PAID:
                return EnumSet.of(SHIPPED, REFUNDED);
            case SHIPPED:
                return EnumSet.of(RECEIVED);
            case RECEIVED:
                return EnumSet.of(COMPLETED);
            case REFUNDED:
                return EnumSet.of(PENDING);
            case COMPLETED:
            case CANCELLED:
            default:
                return EnumSet.noneOf(OrderState.class);
        }
    }

    public boolean canTransitionTo(OrderState target) {
        return allowedTransitions().contains(target);
    }

    /**
     * Bootstrap 3 label CSS class for this state.
     */
    public String getCssClass() {
        switch (this) {
            case PENDING:   return "label-warning";
            case PAID:      return "label-primary";
            case SHIPPED:   return "label-info";
            case RECEIVED:  return "label-success";
            case COMPLETED: return "label-default";
            case CANCELLED: return "label-danger";
            case REFUNDED:  return "label-danger";
            default:        return "label-default";
        }
    }
}
