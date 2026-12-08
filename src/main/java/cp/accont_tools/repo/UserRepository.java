package cp.accont_tools.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import cp.accont_tools.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
   
   User findByEmail(String email);
   User findActive(String email);

   
}