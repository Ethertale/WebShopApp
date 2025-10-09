package io.ethertale.webshopapp2.Seller.Model;

import io.ethertale.webshopapp2.Order.Model.Order;
import io.ethertale.webshopapp2.Product.Model.Product;
import io.ethertale.webshopapp2.User.Model.Roles;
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
@Table(name = "seller")
public class Seller {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column
    @Enumerated(EnumType.STRING)
    private Roles role;

    @Column(nullable = false)
    private String phone;

    @OneToMany(mappedBy = "seller")
    private Set<Product> products;

    @OneToMany(mappedBy = "sellerName")
    private Set<Order> orders;

    @Column(nullable = false, name = "created_on")
    private LocalDateTime createdOn;
}
