package org.zeta.userms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zeta.userms.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    public Optional<User> findByUsername(String username);
}
