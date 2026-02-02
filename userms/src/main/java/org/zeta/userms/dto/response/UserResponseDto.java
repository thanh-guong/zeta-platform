package org.zeta.userms.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.zeta.userms.enumerations.PreferenceEnum;
import org.zeta.userms.enumerations.RoleEnum;
import org.zeta.userms.enumerations.ServiceEnum;

import javax.management.relation.Role;
import java.util.Set;

@Data
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String username;
    private String email;
    private Set<RoleEnum> roles;
    private Set<ServiceEnum> services;
    private Set<PreferenceEnum> preferences;
}
