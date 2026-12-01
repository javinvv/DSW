package com.cifpcesarmanrique.MovieStore.interfaces;

import com.cifpcesarmanrique.MovieStore.models.Role;

public interface IRoleService {
    boolean existsRole(String roleUser);
    Role createRole(Role role);
    Role getRole(String roleName);
}
