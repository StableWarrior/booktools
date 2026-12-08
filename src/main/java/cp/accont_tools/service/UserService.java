package cp.accont_tools.service;


import org.springframework.security.core.userdetails.UserDetailsService;

import cp.accont_tools.entity.User;
import cp.accont_tools.entity.UserRegistrationDto;

import java.util.List;

public interface UserService extends UserDetailsService {
   
   User save(UserRegistrationDto registrationDto);
   List<User> getAll();
   
}