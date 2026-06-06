package com.conceptandcoding.springbootapplication.Service;
import com.conceptandcoding.springbootapplication.DTO.UserDetailsDTO;
import com.conceptandcoding.springbootapplication.Entity.UserDetails;
import com.conceptandcoding.springbootapplication.Repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsService {

    @Autowired
    UserDetailsRepository userDetailsRepository;


    public UserDetails saveUser(UserDetails user)
    {
        return userDetailsRepository.save(user);
    }

    public UserDetailsDTO getUser(Long id)
    {
        return userDetailsRepository.findById(id).get().toDTO();

    }

}
