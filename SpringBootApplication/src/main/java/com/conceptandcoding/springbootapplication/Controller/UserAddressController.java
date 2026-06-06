package com.conceptandcoding.springbootapplication.Controller;
import com.conceptandcoding.springbootapplication.Entity.UserAddress;
import com.conceptandcoding.springbootapplication.Service.UserAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/")
public class UserAddressController {

    @Autowired
    UserAddressService userAddressService;

    @GetMapping("/user-address/{id}")
    public UserAddress fetchUserAddressById(@PathVariable Long id)
    {
        return userAddressService.getAddress(id);
    }
}
