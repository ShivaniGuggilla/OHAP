package com.harinitech.estore.service.user;

import com.harinitech.estore.dtos.UserDto;
import com.harinitech.estore.model.User;
import com.harinitech.estore.request.CreateUserRequest;
import com.harinitech.estore.request.UserUpdateRequest;

public interface IUserService {
    User createUser(CreateUserRequest request);

    User updateUser(UserUpdateRequest request, Long userId);

    User getUserById(Long userId);

    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);

    User getAuthenticatedUser();
}
