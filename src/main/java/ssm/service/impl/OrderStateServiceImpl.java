package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ssm.dao.AdminProductMapper;
import ssm.entity.Order;
import ssm.entity.OrderState;
import ssm.exception.OrderStateException;
import ssm.service.OrderStateService;

import java.util.List;

@Service
@Transactional
public class OrderStateServiceImpl implements OrderStateService {

    @Autowired
    private AdminProductMapper adminProductMapper;

    @Override
    public void transition(String oid, OrderState targetState) {
        // 1. Load current order
        Order order = adminProductMapper.findOrderByOid(oid);
        if (order == null) {
            throw new OrderStateException("\u8ba2\u5355\u4e0d\u5b58\u5728: " + oid);
        }

        OrderState current = OrderState.fromCode(order.getState());

        // 2. Validate transition
        if (!current.canTransitionTo(targetState)) {
            throw new OrderStateException(
                String.format("\u8ba2\u5355\u72b6\u6001\u4e0d\u5141\u8bb8\u53d8\u66f4: %s \u2192 %s (\u8ba2\u5355\u53f7: %s)",
                    current.getLabel(), targetState.getLabel(), oid),
                current.getCode(), targetState.getCode()
            );
        }

        // 3. Execute transition
        int rows = adminProductMapper.updateOrderState(oid, targetState.getCode());
        if (rows != 1) {
            throw new OrderStateException("\u8ba2\u5355\u72b6\u6001\u66f4\u65b0\u5931\u8d25: " + oid);
        }
    }

    @Override
    public int bulkTransition(List<String> oids, OrderState expectedCurrent, OrderState targetState) {
        // Validate the transition rule
        if (!expectedCurrent.canTransitionTo(targetState)) {
            throw new OrderStateException(
                String.format("\u6279\u91cf\u64cd\u4f5c\u4e0d\u5141\u8bb8: %s \u2192 %s",
                    expectedCurrent.getLabel(), targetState.getLabel())
            );
        }

        if (oids == null || oids.isEmpty()) {
            return 0;
        }

        // SQL includes AND state = expectedCurrent guard
        return adminProductMapper.bulkUpdateOrderState(oids, targetState.getCode(), expectedCurrent.getCode());
    }
}
