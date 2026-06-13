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
    AddressMapper mapper;

    @Override
    @Transactional
    public boolean addAddress(Address address) {
        String uid = address.getUid();
        // 用户的第一个地址强制设为默认
        if (mapper.countByUid(uid) == 0) {
            address.setIs_default(1);
        }
        // 如果新增的是默认地址，先清除该用户已有的默认标记
        if (address.getIs_default() == 1) {
            mapper.clearDefault(uid);
        }
        return mapper.addAddress(address) > 0;
    }

    @Override
    @Transactional
    public boolean updateAddress(Address address) {
        // 如果改成默认地址，先清除该用户其它默认标记
        if (address.getIs_default() == 1) {
            mapper.clearDefault(address.getUid());
        }
        return mapper.updateAddress(address) > 0;
    }

    @Override
    public boolean deleteAddress(String aid, String uid) {
        return mapper.deleteAddress(aid, uid) > 0;
    }

    @Override
    public List<Address> findByUid(String uid) {
        return mapper.findByUid(uid);
    }

    @Override
    public Address findByAid(String aid) {
        return mapper.findByAid(aid);
    }

    @Override
    public Address findDefaultByUid(String uid) {
        return mapper.findDefaultByUid(uid);
    }

    @Override
    @Transactional
    public boolean setDefault(String aid, String uid) {
        mapper.clearDefault(uid);
        return mapper.setDefault(aid, uid) > 0;
    }
}
