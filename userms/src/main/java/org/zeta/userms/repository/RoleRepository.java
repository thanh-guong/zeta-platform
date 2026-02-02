package org.zeta.userms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zeta.userms.entity.Role;
import org.zeta.userms.enumerations.RoleEnum;

public interface RoleRepository extends JpaRepository<Role, RoleEnum> {
}
