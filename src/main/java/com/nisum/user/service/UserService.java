package com.nisum.user.service;

import com.nisum.user.controller.dto.UserRequestDTO;
import com.nisum.user.controller.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO saveUser(UserRequestDTO userRequestDTO);
}
