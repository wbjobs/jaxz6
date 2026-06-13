package ssm.exception;

/**
 * 库存不足异常。继承 RuntimeException，确保在 @Transactional 方法中抛出时默认触发事务回滚。
 */
public class OutOfStockException extends RuntimeException {

    public OutOfStockException(String message) {
        super(message);
    }
}
