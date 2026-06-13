package ssm.service;

import ssm.entity.Address;

import java.util.List;

public interface AddressService {

    List<Address> findAllByUid(String uid);

    Address findByAid(String aid);

    boolean addAddress(Address address);

    void updateAddress(Address address);

    void deleteAddress(String aid);

    void setDefaultAddress(String aid, String uid);
}
