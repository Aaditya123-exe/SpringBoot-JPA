package com.conceptandcoding.springbootapplication.Service;


import com.conceptandcoding.springbootapplication.Entity.UserAddress;
import com.conceptandcoding.springbootapplication.Repository.UserAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserAddressService {

    @Autowired
    UserAddressRepository userAddressRepository;

    public UserAddress getAddress(Long id)
    {
        return  userAddressRepository.findById(id).orElse(null);
    }
}
