package com.spendwise_backend.service;

import com.spendwise_backend.dto.UserDto;
import com.spendwise_backend.entity.User;

public interface UserService {
    User registerUser(UserDto userDto);
}
