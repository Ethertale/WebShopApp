package io.ethertale.webshopapp2.Seller.Repo;

import io.ethertale.webshopapp2.Seller.Model.Seller;
import io.ethertale.webshopapp2.User.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SellerRepo extends JpaRepository<Seller, UUID> {
    Optional<Seller> findSellerByEmail(String email);

    Optional<Seller> findSellerByPhone(String phone);

    Optional<Seller> findSellerByName(String name);

    Optional<Seller> findSellerById(UUID id);
}
