package ssm.dao;

import org.apache.ibatis.annotations.Param;
import ssm.entity.Order;

import java.util.List;

public interface OrderMapper {

    /** 按状态查询订单；state 为 null 时返回全部。 */
    List<Order> findOrdersByState(@Param("state") Integer state);

    /** 单条守卫更新：仅当当前 state=fromState 时才更新为 newState，返回受影响行数。 */
    int updateStateGuarded(@Param("oid") String oid,
                           @Param("newState") int newState,
                           @Param("fromState") int fromState);

    /** 批量守卫更新：仅更新当前 state=fromState 的订单，返回实际更新行数。 */
    int batchUpdateStateGuarded(@Param("oids") List<String> oids,
                                @Param("newState") int newState,
                                @Param("fromState") int fromState);
}
