package ssm.dao;

import org.apache.ibatis.annotations.Param;
import ssm.entity.Address;

import java.util.List;

public interface AddressMapper {

    List<Address> findAllByUid(@Param("uid") String uid);

    Address findByAid(@Param("aid") String aid);

    int addAddress(Address address);

    void updateAddress(Address address);

    void deleteAddress(@Param("aid") String aid);

    void clearDefault(@Param("uid") String uid);

    void setDefault(@Param("aid") String aid);
}
