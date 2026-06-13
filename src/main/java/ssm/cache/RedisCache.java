package ssm.cache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;
import ssm.utils.ProtoStuffSerializerUtil;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;

@Component
public class RedisCache {
    
    @Autowired
    private RedisTemplate<Serializable, Object> redisTemplate;

    //首页分类列表缓存的key
    public static final String KEY_CATEGORY_LIST = "categoryListJson";
    //首页热门商品缓存的key
    public static final String KEY_HOT_PRODUCT_LIST = "hotProductList";
    //首页最新商品缓存的key
    public static final String KEY_NEW_PRODUCT_LIST = "newProductList";
    //缓存默认过期时间(单位:秒)，1小时，防止Redis内存无限增长
    public static final long DEFAULT_EXPIRE_TIME = 3600;

    /**
     * function:根据key读取缓存
     * @param key
     * @return key对应的缓存对象
     */
    public Object get(final String key){
        Object result = null;
        ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
        result = operations.get(key);
        return result;
    }

    /**
     * function:写入缓存
     * @param key
     * @param value
     * @return
     */
    public boolean set(final String key, Object value){
        boolean result = false;
        try {
            ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
            operations.set(key, value);
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * function:写入缓存并设置过期时间
     * @param key
     * @param value
     * @param expireTime 过期时间(单位:秒)
     * @return
     */
    public boolean set(final String key, Object value, long expireTime){
        boolean result = false;
        try {
            ValueOperations<Serializable, Object> operations = redisTemplate.opsForValue();
            operations.set(key, value, expireTime, TimeUnit.SECONDS);
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * function:根据key删除缓存
     * @param key
     */
    public void delete(final String key){
        redisTemplate.delete(key);
    }

    public <T> T getCache(final String key, Class<T> targetClass) {
        byte[] result = redisTemplate.execute(new RedisCallback<byte[]>() {
            @Override
            public byte[] doInRedis(RedisConnection connection) throws DataAccessException {
                return connection.get(key.getBytes());
            }
        });
        if (result == null) {
            return null;
        }
        return ProtoStuffSerializerUtil.deserialize(result, targetClass);
    }



}
