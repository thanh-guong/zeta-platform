package org.zeta.userms.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.zeta.userms.dto.request.PreferencesPatchRequestDto;
import org.zeta.userms.dto.request.UserRequestDto;
import org.zeta.userms.dto.response.UserResponseDto;
import org.zeta.userms.entity.Role;
import org.zeta.userms.entity.User;
import org.zeta.userms.entity.embeddedid.UserRoleId;
import org.zeta.userms.entity.relationship.UserJoinRole;
import org.zeta.userms.enumerations.PreferenceEnum;
import org.zeta.userms.enumerations.RoleEnum;
import org.zeta.userms.logging.DebugLogging;
import org.zeta.userms.logging.InfoLogging;
import org.zeta.userms.logging.WarnLogging;
import org.zeta.userms.mapper.UserMapper;
import org.zeta.userms.repository.RoleRepository;
import org.zeta.userms.repository.UserRepository;

import java.util.*;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserMapper userMapper, UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto getById(Long id) {
        // Creating user
        log.debug(DebugLogging.REPOSITORY_CALL_FOR_RETRIEVING_USER, id);
        Optional<User> user = userRepository.findById(id); // TODO orElseThrow

        return user.map(userMapper::toDto).orElse(null);
    }

    public UserResponseDto create(UserRequestDto userRequestDto) {
        // Creating user
        log.debug(DebugLogging.REPOSITORY_CALL_FOR_CREATING_USER, userRequestDto.getUsername());
        User user = userMapper.toEntity(userRequestDto);

        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        // Assigning default role to user
        log.debug(DebugLogging.REPOSITORY_CALL_FOR_RETRIEVING_ROLE, RoleEnum.USER);
        Optional<Role> optionalUserDefaultRole = roleRepository.findById(RoleEnum.USER); // TODO orElseThrow

        if(optionalUserDefaultRole.isPresent()) {
            Role defaultRole = optionalUserDefaultRole.get();
            UserJoinRole userJoinRole = new UserJoinRole();
            userJoinRole.setUser(user);
            userJoinRole.setRole(defaultRole);
            userJoinRole.setId(new UserRoleId(user.getId(), defaultRole.getId()));

            user.setRoles(new HashSet<>());
            user.getRoles().add(userJoinRole);

            user = userRepository.save(user);
        }

        return (user != null) ? userMapper.toDto(user) : null;
    }

    public UserResponseDto authenticate(String username, String password) {
        log.info(InfoLogging.AUTHENTICATING_USER, username);

        // Retrieve user
        User user = userRepository.findByUsername(username).orElse(null);

        // Password check
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            log.info(InfoLogging.AUTHENTICATION_SUCCESSFUL_FOR_USER, username);
            return userMapper.toDto(user);
        }

        // If not found
        if(user == null) {
            log.warn(WarnLogging.USER_NOT_FOUND, username);
        }

        // Authentication failed
        log.warn(WarnLogging.AUTHENTICATION_FAILED_FOR_USER, username);
        return null;
    }

    @Override
    public UserResponseDto addAndRemovePreferences(Long userId, PreferencesPatchRequestDto preferencesUpdateDto) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return null;
        if (user.getPreferences() == null || user.getPreferences().isEmpty()) user.setPreferences(new HashSet<>());

        // Add preferences
        List<PreferenceEnum> addPreferences = preferencesUpdateDto.getAdd();
        if (addPreferences != null && !addPreferences.isEmpty()) {
            // TODO retrieve add preferences from db
            // TODO add preferences in user
        }

        // Remove preferences
        List<PreferenceEnum> removePreferences = preferencesUpdateDto.getAdd();
        if (removePreferences != null && !removePreferences.isEmpty()) {
            // TODO retrieve remove preferences from db
            // TODO remove preferences in user
        }

        user = userRepository.save(user);
        return userMapper.toDto(user);
    }
}
