package org.cifpcm.HyruleCatalog.repositories;

import org.cifpcm.HyruleCatalog.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUserName(String username);
    boolean existsUserByUserName(String userName);
    boolean existsUserByEmail(String email);
}
