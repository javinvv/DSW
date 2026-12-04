package org.cifpcm.HyruleCatalog.interfaces;

import org.cifpcm.HyruleCatalog.models.User;

public interface IUserService {
    boolean existsByUserName(String user);
    void createUser(User user);
    boolean existsByEmail(String email);
}
