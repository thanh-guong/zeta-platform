package org.zeta.userms.service;

import org.zeta.userms.dto.request.PreferencesPatchRequestDto;
import org.zeta.userms.dto.request.UserRequestDto;
import org.zeta.userms.dto.response.UserResponseDto;

public interface UserService {
    public UserResponseDto getById(Long id);
    public UserResponseDto create(UserRequestDto userRequestDto);
    public UserResponseDto authenticate(String username, String password);
    public UserResponseDto addAndRemovePreferences(Long id, PreferencesPatchRequestDto preferencesUpdateDto);
}
