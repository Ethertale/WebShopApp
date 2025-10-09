package io.ethertale.webshopapp2.Order.Model;

import io.ethertale.webshopapp2.Product.Model.Product;
import io.ethertale.webshopapp2.Seller.Model.Seller;
import io.ethertale.webshopapp2.User.Model.User;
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
@Table(name = "customer_order")
public class Order {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User customerName;

    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller sellerName;

    @Column(nullable = false, unique = true, name = "order_number")
    private String orderNumber;

    @Column(nullable = false, name = "created_on")
    private LocalDateTime createdOn;

    @Column(nullable = false, name = "delivery_date")
    private LocalDateTime deliveryDate;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false, name = "payment_type")
    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;

    @OneToMany(mappedBy = "order")
    private Set<Product> products;

}
