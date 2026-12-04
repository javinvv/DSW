package org.cifpcm.HyruleCatalog.interfaces;

import org.cifpcm.HyruleCatalog.models.Role;

public interface IRoleService {
    boolean existsRole(String roleUser);
    Role createRole(Role role);
    Role getRole(String roleName);
}
