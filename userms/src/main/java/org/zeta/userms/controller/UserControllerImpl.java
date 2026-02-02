package org.zeta.userms.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.zeta.userms.dto.request.PreferencesPatchRequestDto;
import org.zeta.userms.dto.request.UserRequestDto;
import org.zeta.userms.dto.response.UserResponseDto;
import org.zeta.userms.logging.InfoLogging;
import org.zeta.userms.service.UserService;

import java.util.Set;

@RestController
@Slf4j
public class UserControllerImpl implements UserController {

    private final UserService userService;

    public UserControllerImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<UserResponseDto> get(Long id) {
        log.info(InfoLogging.RETRIEVING_USER, id);
        UserResponseDto userDto = userService.getById(id);
        if (userDto != null) {
            return ResponseEntity.ok(userDto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<UserResponseDto> post(@RequestBody UserRequestDto userRequestDto) {
        log.info(InfoLogging.CREATING_USER, userRequestDto.getUsername());
        UserResponseDto userResponseDto = userService.create(userRequestDto);
        return (userResponseDto != null) ? ResponseEntity.ok(userResponseDto) : new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Override
    public ResponseEntity<UserResponseDto> patchPreferences(Long id, PreferencesPatchRequestDto preferencesUpdateDto) {
        log.info(InfoLogging.UPDATING_USER_PREFERENCIES, id);
        UserResponseDto updatedUser = userService.addAndRemovePreferences(id, preferencesUpdateDto);
        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
