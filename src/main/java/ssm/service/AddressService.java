package ssm.service;

import ssm.entity.Address;

import java.util.List;

public interface AddressService {

    boolean addAddress(Address address);

    boolean updateAddress(Address address);

    boolean deleteAddress(String aid, String uid);

    List<Address> findByUid(String uid);

    Address findByAid(String aid);

    Address findDefaultByUid(String uid);

    boolean setDefault(String aid, String uid);
}
