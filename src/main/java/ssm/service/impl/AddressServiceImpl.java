package ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ssm.dao.AddressMapper;
import ssm.entity.Address;
import ssm.service.AddressService;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    AddressMapper addressMapper;

    @Override
    public List<Address> findAllByUid(String uid) {
        return addressMapper.findAllByUid(uid);
    }

    @Override
    public Address findByAid(String aid) {
        return addressMapper.findByAid(aid);
    }

    @Override
    public boolean addAddress(Address address) {
        int row = addressMapper.addAddress(address);
        return row > 0;
    }

    @Override
    public void updateAddress(Address address) {
        addressMapper.updateAddress(address);
    }

    @Override
    public void deleteAddress(String aid) {
        addressMapper.deleteAddress(aid);
    }

    @Override
    @Transactional
    public void setDefaultAddress(String aid, String uid) {
        addressMapper.clearDefault(uid);
        addressMapper.setDefault(aid);
    }
}
