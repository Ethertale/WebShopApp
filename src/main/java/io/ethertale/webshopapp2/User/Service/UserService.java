package io.ethertale.webshopapp2.User.Service;

import io.ethertale.webshopapp2.Config.Validator;
import io.ethertale.webshopapp2.Exceptions.*;
import io.ethertale.webshopapp2.Security.AuthDetailsUser;
import io.ethertale.webshopapp2.User.Model.Roles;
import io.ethertale.webshopapp2.User.Model.User;
import io.ethertale.webshopapp2.User.Repo.UserRepo;
import io.ethertale.webshopapp2.Web.DTO.UserRegisterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
public class UserService implements UserDetailsService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    public static final Pattern VALID_EMAIL_ADDRESS_REGEX = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);
    public static final Pattern VALID_PHONE_NUMBER_REGEX = Pattern.compile("^(\\\\+\\\\d{1,3}( )?)?((\\\\(\\\\d{1,3}\\\\))|\\\\d{1,3})[- .]?\\\\d{3,4}[- .]?\\\\d{4}$");

    @Autowired
    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(UserRegisterDTO registerDTO) {
        if (userRepo.findUserByEmail(registerDTO.getEmail()).isPresent() || userRepo.findUserByPhone(registerDTO.getPhone()).isPresent()) {
            throw new RegisterUserAlreadyExists();
        }
        if (registerDTO.getPassword().length() < 8) {
            throw new RegisterInvalidPassword();
        }
        if (!Validator.validateEmail(registerDTO.getEmail())) {
            throw new RegisterInvalidEmail();
        }
        if (!Validator.validatePhoneNumber(registerDTO.getPhone())) {
            throw new RegisterInvalidPhoneNumber();
        }

        User newUser = User.builder()
                .firstName(registerDTO.getFirstName())
                .lastName(registerDTO.getLastName())
                .role(Roles.USER)
                .email(registerDTO.getEmail())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .phone(registerDTO.getPhone())
                .favorites(new HashSet<>())
                .orders(new HashSet<>())
                .createdOn(LocalDateTime.now())
                .build();

        userRepo.save(newUser);
    }

    public User getUserByEmail(String email) {return userRepo.findUserByEmail(email).orElseThrow(BaseUserDoesNotExist::new);}

    public User getUserById(UUID id){return userRepo.findById(id).orElseThrow(BaseUserDoesNotExist::new);}

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepo.findUserByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));

        return new AuthDetailsUser(user.getId(), user.getFirstName(), user.getLastName(), user.getRole(), user.getEmail(), user.getPassword(), user.getPhone(), user.getFavorites(), user.getOrders(), user.getCreatedOn());
    }

}
