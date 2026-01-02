package com.user_service.User_service.Service;

import com.user_service.User_service.Model.User;
import com.user_service.User_service.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public  Page getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new RuntimeException ("User Not Found!..."+id));
    }

    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id);

        if(userDetails.getFirstname()!=null){
            user.setFirstname(user.getFirstname());
        }
        if (userDetails.getLastname()!= null) {
            user.setLastname(userDetails.getLastname());
        }
        if (userDetails.getEmail() != null) {
            user.setEmail(userDetails.getEmail());
        }
        if (userDetails.getPhoneNumber() != null) {
            user.setPhoneNumber(userDetails.getPhoneNumber());
        }
        if (userDetails.getDepartment() != null) {
            user.setDepartment(userDetails.getDepartment());
        }
        if (userDetails.getPosition() != null) {
            user.setPosition(userDetails.getPosition());
        }

        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);

    }

    @Transactional
    public void deleteUser(Long id) {
        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    public Page searchUsers(String query, Pageable pageable) {
        return userRepository.searchUsers(query,pageable);
    }

    @Transactional
    public  User createUser(User user) {
        user.setFirstname(user.getFirstname());
        user.setLastname(user.getLastname());
        user.setEmail(user.getEmail());
        user.setPhoneNumber(user.getPhoneNumber());
        user.setDepartment(user.getDepartment());
        user.setPosition(user.getPosition());
        user.setProfilePicture(user.getProfilePicture());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }
}
