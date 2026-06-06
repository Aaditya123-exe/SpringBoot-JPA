package com.conceptandcoding.springbootapplication.Entity;
import com.conceptandcoding.springbootapplication.DTO.UserDetailsDTO;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.annotation.SimpleObjectIdResolver;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Getter
@Setter
@Table(name = "user_details", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
        },
        indexes = {
                @Index(name = "index_email", columnList = "email"),
        })
@Entity

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id",
        resolver = SimpleObjectIdResolver.class
)

@Cache(usage = CacheConcurrencyStrategy.READ_WRITE, region = "userDetailsCache")
public class UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="full_name",unique = true,nullable = false,length = 255)
    private String name;
    private String email;
    private String phone;

//    @JsonManagedReference
    @JoinColumn(name="address_id",referencedColumnName = "id")
    @OneToOne(cascade = CascadeType.ALL,fetch=FetchType.LAZY)
    private UserAddress address;

    public UserDetails() {
    }

    public UserDetails(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public UserDetailsDTO toDTO()
    {
        return  new UserDetailsDTO(this);
    }

}
