package com.conceptandcoding.springbootapplication.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.annotation.SimpleObjectIdResolver;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//how to add all getters and setters
@Getter
@Setter
@Table(name="user_address")
@Entity

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        resolver = SimpleObjectIdResolver.class
)

public class UserAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String pinCode;
//    @JsonBackReference
    @OneToOne(mappedBy = "address",fetch = FetchType.EAGER)
    private UserDetails userDetails;

    public UserAddress()
    {

    }

}
