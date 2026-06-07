package com.ijse.hdse.AAD.service;

import com.ijse.hdse.AAD.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO saveUser(UserDTO userDTO);

    List<UserDTO> getUsers();

    UserDTO getUserDetail(long userId);

    UserDTO updateUser(UserDTO userDTO);

    void updateUserStatus(UserDTO userDTO);

    void deleteUser(long userId);
}
