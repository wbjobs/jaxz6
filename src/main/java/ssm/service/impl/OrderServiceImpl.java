package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ssm.dao.OrderMapper;
import ssm.entity.Order;
import ssm.entity.OrderAction;
import ssm.entity.OrderStatus;
import ssm.service.OrderService;
import ssm.vo.TransitionResult;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public List<Order> findOrdersByState(Integer state) {
        return orderMapper.findOrdersByState(state);
    }

    @Override
    @Transactional
    public TransitionResult changeState(String action, List<String> oids) {
        OrderAction act = OrderAction.fromKey(action);
        if (act == null) {
            return new TransitionResult(false, oids == null ? 0 : oids.size(), 0, "未知的操作类型");
        }
        if (oids == null || oids.isEmpty()) {
            return new TransitionResult(false, 0, 0, "未选择任何订单");
        }

        int from = act.getFromState();
        int to = act.getToState();
        // 双重保险：先用状态机校验该边是否合法（DB 层还有 where state=fromState 守卫）
        if (!OrderStatus.isValidTransition(from, to)) {
            return new TransitionResult(false, oids.size(), 0, "非法的状态流转");
        }

        int total = oids.size();
        int updated = orderMapper.batchUpdateStateGuarded(oids, to, from);
        int skipped = total - updated;

        String fromLabel = OrderStatus.labelOf(from);
        String toLabel = OrderStatus.labelOf(to);
        StringBuilder msg = new StringBuilder();
        msg.append("成功将 ").append(updated).append(" 笔订单由「")
                .append(fromLabel).append("」更新为「").append(toLabel).append("」");
        if (skipped > 0) {
            msg.append("；").append(skipped).append(" 笔因当前状态不满足被跳过");
        }
        return new TransitionResult(updated > 0, total, updated, msg.toString());
    }
}
