package ssm.dao;

import org.apache.ibatis.annotations.Param;
import ssm.entity.Address;

import java.util.List;

public interface AddressMapper {

    int addAddress(Address address);

    int updateAddress(Address address);

    int deleteAddress(@Param("aid") String aid, @Param("uid") String uid);

    List<Address> findByUid(@Param("uid") String uid);

    Address findByAid(@Param("aid") String aid);

    Address findDefaultByUid(@Param("uid") String uid);

    int countByUid(@Param("uid") String uid);

    int clearDefault(@Param("uid") String uid);

    int setDefault(@Param("aid") String aid, @Param("uid") String uid);
}
