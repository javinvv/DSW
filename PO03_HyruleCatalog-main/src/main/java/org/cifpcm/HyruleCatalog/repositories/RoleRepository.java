package org.cifpcm.HyruleCatalog.repositories;

import org.cifpcm.HyruleCatalog.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findByName(String name);
    boolean existsRoleByName(String name);
}
