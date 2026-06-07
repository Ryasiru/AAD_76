package com.ijse.hdse.AAD.service.impl;

import com.ijse.hdse.AAD.dto.UserDTO;
import com.ijse.hdse.AAD.entity.User;
import com.ijse.hdse.AAD.enumaration.UserStatus;
import com.ijse.hdse.AAD.repository.UserRepository;
import com.ijse.hdse.AAD.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO saveUser(UserDTO userDTO) {
        log.info("Execute method saveUser() dto{}",userDTO);

        User user = new User();
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setDob(userDTO.getDob());
        user.setStatus(userDTO.getStatus());

        User savedUser = userRepository.save(user);
        log.info("User Saved...");

        UserDTO responseDTO = new UserDTO();
        responseDTO.setUserId(savedUser.getUserId());
        responseDTO.setFirstName(savedUser.getFirstName());
        responseDTO.setLastName(savedUser.getLastName());
        responseDTO.setDob(savedUser.getDob());
        responseDTO.setStatus(savedUser.getStatus());

        log.info("Saved user returned....");
        return responseDTO;

    }

    @Override
    public List<UserDTO> getUsers() {
        log.info("Execute method getUsers()");
        try{

            List<UserDTO> responseList = new ArrayList<>();

            List<User> userList = userRepository.findAll();

            for (User user: userList) {
                UserDTO dto = new UserDTO();
                dto.setUserId(user.getUserId());
                dto.setFirstName(user.getFirstName());
                dto.setLastName(user.getLastName());
                dto.setStatus(user.getStatus());
                dto.setDob(user.getDob());

                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in method getUsers() :"+e.getMessage());
            throw e;
        }
    }

    @Override
    public UserDTO getUserDetail(long userId) {
        log.info("Execute method getUserDetail userId{}",userId);
        try{

            Optional<User> optionalUser = userRepository.findById(userId);
            if(!optionalUser.isPresent()){
                throw new RuntimeException("Cannot find the user");
            }

            User user = optionalUser.get();
            UserDTO dto = new UserDTO();
            dto.setUserId(user.getUserId());
            dto.setStatus(user.getStatus());

            return dto;


        }catch (Exception e){
            log.error("Error in getUserDetail : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO) {
        log.info("Execute method updateUser() dto{}",userDTO);
        try{

            Optional<User> optionalUser = userRepository.findById(userDTO.getUserId());
            if(!optionalUser.isPresent())
                throw new RuntimeException("Sorry, related user is not found.");

            User user = optionalUser.get();
            user.setFirstName(userDTO.getFirstName());
            user.setLastName(userDTO.getLastName());
            user.setDob(userDTO.getDob());
            user.setStatus(userDTO.getStatus());

            User savedUser = userRepository.save(user);

            UserDTO dto = new UserDTO();
            dto.setUserId(savedUser.getUserId());
            dto.setFirstName(savedUser.getFirstName());
            dto.setLastName(savedUser.getLastName());
            dto.setDob(savedUser.getDob());
            dto.setStatus(savedUser.getStatus());

            return dto;

        }catch (Exception e){
            log.error("Error in updateUser : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateUserStatus(UserDTO userDTO) {
        log.info("Execute method updateUserStatus() dto{}",userDTO);
        try{

            Optional<User> optionalUser = userRepository.findById(userDTO.getUserId());
            if(!optionalUser.isPresent())
                throw new RuntimeException("Sorry, related user is not found");

            if(userDTO.getStatus()==null)
                throw new RuntimeException("Sorry, user status is not found...");

            User user = optionalUser.get();
            user.setStatus(userDTO.getStatus());
            userRepository.save(user);


        }catch (Exception e){
            log.error("Error in updateUserStatus : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void deleteUser(long userId) {
        log.info("Execute method deleteUser() id{}",userId);
        try{

            Optional<User> optionalUser = userRepository.findById(userId);
            if(!optionalUser.isPresent())
                throw new RuntimeException("Sorry, related user is not found....");

            User user = optionalUser.get();
            user.setStatus(UserStatus.REMOVED);

            userRepository.save(user);

        }catch (Exception e){
            log.error("Error in deleteUser : "+e.getMessage());
            throw e;
        }
    }
}
