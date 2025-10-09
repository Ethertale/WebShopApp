package io.ethertale.webshopapp2.User.Service;

import io.ethertale.webshopapp2.Security.AuthDetailsUser;
import io.ethertale.webshopapp2.User.Model.User;
import io.ethertale.webshopapp2.User.Repo.UserRepo;
import io.ethertale.webshopapp2.Web.DTO.UserRegisterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService implements UserDetailsService {

    private final UserRepo userRepo;

    @Autowired
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public void registerUser(UserRegisterDTO registerDTO) {
        //TODO Add Exceptions and register user
    }
    public User getUserByEmail(String email) {return null;}
    public User getUserById(UUID id){return userRepo.findById(id).orElse(null);}

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepo.findUserByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));

        return new AuthDetailsUser(user.getId(), user.getFirstName(), user.getLastName(), user.getRole(), user.getEmail(), user.getPassword(), user.getPhone(), user.getFavorites(), user.getOrders(), user.getCreatedOn());
    }
}
