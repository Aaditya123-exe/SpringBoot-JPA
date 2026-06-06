package com.conceptandcoding.springbootapplication.DTO;
import com.conceptandcoding.springbootapplication.Entity.UserAddress;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class UserAddressDTO {
    private String street;
    private String city;
    private String state;
    private String country;
    private String pincode;

    public UserAddressDTO(UserAddress address) {
        this.street = address.getStreet();
        this.city = address.getCity();
        this.state = address.getState();
        this.country = address.getCountry();
        this.pincode = address.getPinCode();
    }
}
