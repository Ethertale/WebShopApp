package io.ethertale.webshopapp2.User.Model;

import io.ethertale.webshopapp2.Order.Model.Order;
import io.ethertale.webshopapp2.Product.Model.Product;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, name = "first_name")
    private String firstName;

    @Column(nullable = false, name = "last_name")
    private String lastName;

    @Column
    @Enumerated(EnumType.STRING)
    private Roles role;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String phone;

    @OneToMany(mappedBy = "favoritedBy")
    private Set<Product> favorites;

    @OneToMany(mappedBy = "customerName")
    private Set<Order> orders;

    @Column(nullable = false, name = "created_on")
    private LocalDateTime createdOn;
}
