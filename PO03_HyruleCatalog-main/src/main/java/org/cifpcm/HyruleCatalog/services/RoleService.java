package org.cifpcm.HyruleCatalog.services;

import org.cifpcm.HyruleCatalog.interfaces.IRoleService;
import org.cifpcm.HyruleCatalog.models.Role;
import org.cifpcm.HyruleCatalog.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService implements IRoleService {
    @Autowired
    private RoleRepository rr;

    @Override
    public boolean existsRole(String roleName) {
        return rr.existsRoleByName(roleName);
    }

    @Override
    public Role createRole(Role role) {
        return rr.save(role);
    }

    @Override
    public Role getRole(String roleName) {
        return rr.findByName(roleName);
    }
}