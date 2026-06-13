package ssm.service;

import ssm.entity.Order;
import ssm.vo.TransitionResult;

import java.util.List;

public interface OrderService {

    /** 按状态查询订单；state 为 null 时返回全部。 */
    List<Order> findOrdersByState(Integer state);

    /**
     * 执行订单状态流转（单条或批量），带合法性校验。
     * @param action 操作动词（pay/ship/receive/complete/cancel/refund）
     * @param oids   目标订单号集合
     */
    TransitionResult changeState(String action, List<String> oids);
}
