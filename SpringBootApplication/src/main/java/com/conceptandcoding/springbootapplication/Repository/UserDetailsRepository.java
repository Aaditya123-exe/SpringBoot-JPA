package com.conceptandcoding.springbootapplication.Repository;


import com.conceptandcoding.springbootapplication.Entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDetailsRepository extends JpaRepository<UserDetails,Long> {

}
