package org.zeta.userms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.zeta.userms.constants.RequestMappingConstants;
import org.zeta.userms.dto.request.PreferencesPatchRequestDto;
import org.zeta.userms.dto.request.UserRequestDto;
import org.zeta.userms.dto.response.UserResponseDto;

@RequestMapping(RequestMappingConstants.REQUEST_MAPPING_USER)
public interface UserController {

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> get(@PathVariable Long id);

    @PostMapping()
    public ResponseEntity<UserResponseDto> post(UserRequestDto user);

    @PatchMapping("/{id}/preferences")
    public ResponseEntity<UserResponseDto> patchPreferences(
            @PathVariable Long id,
            @RequestBody PreferencesPatchRequestDto preferencesUpdateDto
    );
}
