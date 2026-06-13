package ssm.service;

import ssm.entity.OrderState;

import java.util.List;

/**
 * Centralized order state transition service.
 * Validates transitions using the OrderState enum before executing DB updates.
 */
public interface OrderStateService {

    /**
     * Validate and execute a single order state transition.
     *
     * @param oid         order ID
     * @param targetState desired new state
     * @throws ssm.exception.OrderStateException if transition is invalid
     */
    void transition(String oid, OrderState targetState);

    /**
     * Bulk transition: only updates orders whose current state matches expectedCurrent.
     *
     * @return count of successfully transitioned orders
     */
    int bulkTransition(List<String> oids, OrderState expectedCurrent, OrderState targetState);
}
