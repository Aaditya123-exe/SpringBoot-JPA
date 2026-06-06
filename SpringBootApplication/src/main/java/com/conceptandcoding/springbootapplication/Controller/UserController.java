package com.conceptandcoding.springbootapplication.Controller;
import com.conceptandcoding.springbootapplication.DTO.UserDetailsDTO;
import com.conceptandcoding.springbootapplication.Entity.UserDetails;
import com.conceptandcoding.springbootapplication.Service.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/")
public class UserController
{
    @Autowired
    UserDetailsService userDetailsService;

    @PostMapping("/add-user")
    public UserDetails addUser(@RequestBody UserDetails user)
    {
       return userDetailsService.saveUser(user);

    }

    @GetMapping("/get-user/{id}")
    public UserDetailsDTO getUserById(@PathVariable("id") Long id)
    {
        return userDetailsService.getUser(id);
    }
}
