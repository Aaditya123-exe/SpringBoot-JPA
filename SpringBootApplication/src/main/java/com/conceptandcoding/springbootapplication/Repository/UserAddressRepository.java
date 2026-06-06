package com.conceptandcoding.springbootapplication.Repository;


import com.conceptandcoding.springbootapplication.Entity.UserAddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAddressRepository extends JpaRepository<UserAddress,Long> {

}
