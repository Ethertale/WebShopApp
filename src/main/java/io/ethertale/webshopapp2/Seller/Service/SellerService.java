package io.ethertale.webshopapp2.Seller.Service;

import io.ethertale.webshopapp2.Config.Validator;
import io.ethertale.webshopapp2.Exceptions.*;
import io.ethertale.webshopapp2.Security.AuthDetailsSeller;
import io.ethertale.webshopapp2.Seller.Model.Seller;
import io.ethertale.webshopapp2.Seller.Repo.SellerRepo;
import io.ethertale.webshopapp2.User.Model.Roles;
import io.ethertale.webshopapp2.Web.DTO.SellerRegisterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.UUID;

@Service
public class SellerService implements UserDetailsService {

    private final SellerRepo sellerRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SellerService(SellerRepo sellerRepo, PasswordEncoder passwordEncoder) {
        this.sellerRepo = sellerRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerSeller(SellerRegisterDTO sellerRegisterDTO) {
        if  (sellerRepo.findSellerByEmail(sellerRegisterDTO.getEmail()).isPresent() || sellerRepo.findSellerByPhone(sellerRegisterDTO.getPhone()).isPresent() || sellerRepo.findSellerByName(sellerRegisterDTO.getName()).isPresent()) {
            throw new RegisterSellerAlreadyExists();
        }
        if (sellerRegisterDTO.getPassword().length() < 8) {
            throw new RegisterInvalidPassword();
        }
        if (!Validator.validateEmail(sellerRegisterDTO.getEmail())){
            throw new RegisterInvalidEmail();
        }
        if (!Validator.validatePhoneNumber(sellerRegisterDTO.getPhone())) {
            throw new RegisterInvalidPhoneNumber();
        }

        Seller newSeller = Seller.builder()
                .name(sellerRegisterDTO.getName())
                .email(sellerRegisterDTO.getEmail())
                .password(passwordEncoder.encode(sellerRegisterDTO.getPassword()))
                .phone(sellerRegisterDTO.getPhone())
                .role(Roles.SELLER)
                .products(new HashSet<>())
                .orders(new HashSet<>())
                .createdOn(LocalDateTime.now())
                .build();

        sellerRepo.save(newSeller);
    };

    public Seller getSellerByEmail(String email) {return sellerRepo.findSellerByEmail(email).orElseThrow(BaseSellerDoesNotExist::new);}
    public Seller getSellerById(UUID id) {return sellerRepo.findSellerById(id).orElseThrow(BaseSellerDoesNotExist::new);}

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Seller seller = sellerRepo.findSellerByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));

        return new AuthDetailsSeller(seller.getId(), seller.getName(), seller.getEmail(), seller.getPassword(), seller.getRole(), seller.getPhone(), seller.getProducts(), seller.getOrders(), seller.getCreatedOn());
    }
}
