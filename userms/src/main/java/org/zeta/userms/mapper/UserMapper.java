package org.zeta.userms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import org.zeta.userms.dto.request.UserRequestDto;
import org.zeta.userms.dto.response.UserResponseDto;
import org.zeta.userms.entity.Preference;
import org.zeta.userms.entity.Service;
import org.zeta.userms.entity.User;
import org.zeta.userms.entity.relationship.UserJoinPreference;
import org.zeta.userms.entity.relationship.UserJoinRole;
import org.zeta.userms.entity.relationship.UserJoinService;
import org.zeta.userms.enumerations.PreferenceEnum;
import org.zeta.userms.enumerations.RoleEnum;
import org.zeta.userms.enumerations.ServiceEnum;
import org.zeta.userms.service.UserService;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    @Mapping(target = "roles", source = "roles", qualifiedByName = "userRolesToEnum")
    @Mapping(target = "services", source = "services", qualifiedByName = "userServicesToEnum")
    @Mapping(target = "preferences", source = "preferences", qualifiedByName = "userPreferencesToEnum")
    UserResponseDto toDto(User user);

    @Named("userRolesToEnum")
    default Set<RoleEnum> mapUserRoles(Set<UserJoinRole> userJoinRoles) {
        return userJoinRoles == null
                ? null
                : userJoinRoles.stream()
                .map(ur -> ur.getRole().getId())
                .collect(Collectors.toSet());
    }

    @Named("userServicesToEnum")
    default Set<ServiceEnum> mapUserServices(Set<UserJoinService> userServices) {
        return userServices == null
                ? null
                : userServices.stream()
                .map(us -> us.getService().getId())
                .collect(Collectors.toSet());
    }

    @Named("userPreferencesToEnum")
    default Set<PreferenceEnum> mapUserPreferences(Set<UserJoinPreference> userPreferences) {
        return userPreferences == null
                ? null
                : userPreferences.stream()
                .map(up -> up.getPreference().getId())
                .collect(Collectors.toSet());
    }

    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "services", ignore = true)
    @Mapping(target = "preferences", ignore = true)
    User toEntity(UserRequestDto dto);
}
