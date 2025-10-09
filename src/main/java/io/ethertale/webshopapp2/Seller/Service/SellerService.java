package io.ethertale.webshopapp2.Seller.Service;

import io.ethertale.webshopapp2.Security.AuthDetailsSeller;
import io.ethertale.webshopapp2.Seller.Model.Seller;
import io.ethertale.webshopapp2.Seller.Repo.SellerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SellerService implements UserDetailsService {

    private final SellerRepo sellerRepo;

    @Autowired
    public SellerService(SellerRepo sellerRepo) {
        this.sellerRepo = sellerRepo;
    }

    //TODO Add methods to register Seller and create exceptions


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Seller seller = sellerRepo.findSellerByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));

        return new AuthDetailsSeller(seller.getId(), seller.getName(), seller.getEmail(), seller.getPassword(), seller.getRole(), seller.getPhone(), seller.getProducts(), seller.getOrders(), seller.getCreatedOn());
    }
}
