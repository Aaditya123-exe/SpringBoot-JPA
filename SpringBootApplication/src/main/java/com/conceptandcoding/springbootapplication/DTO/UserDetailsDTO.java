package com.conceptandcoding.springbootapplication.DTO;
import com.conceptandcoding.springbootapplication.Entity.UserDetails;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetailsDTO {
    private long id;
    private String name;
    private String phone;
    private String address;;

    public UserDetailsDTO(UserDetails userDetails)
    {
        this.id=userDetails.getId();
        this.name=userDetails.getName();
        this.phone=userDetails.getPhone();
        System.out.println("Going to query user address here now");
        this.address=userDetails.getAddress()!=null?userDetails.getAddress().getStreet():null;
    }
}
