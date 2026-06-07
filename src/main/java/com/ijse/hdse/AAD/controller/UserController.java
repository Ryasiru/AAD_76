package com.ijse.hdse.AAD.controller;

import com.ijse.hdse.AAD.dto.UserDTO;
import com.ijse.hdse.AAD.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)//response turns to json string
    public UserDTO saveUser(@RequestBody UserDTO userDTO){
        return userService.saveUser(userDTO);
    }

    @GetMapping(value = "/all",produces = MediaType.APPLICATION_JSON_VALUE)
    public List<UserDTO> getAllUsers(){
        return userService.getUsers();
    }

    @GetMapping(value = "/{userId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public UserDTO getUserDetails(@PathVariable long userId){
        return userService.getUserDetail(userId);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public UserDTO updateUserData(@RequestBody UserDTO userDTO){
        return userService.updateUser(userDTO);
    }

    @PatchMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String updateUserStatus(@RequestBody UserDTO userDTO){
        userService.updateUserStatus(userDTO);
        return "User status updated successfully...";
    }

    @DeleteMapping(value = "/{userId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public String deleteUser(@PathVariable long userId){
        userService.deleteUser(userId);
        return "User deleted successfully...";
    }
}
