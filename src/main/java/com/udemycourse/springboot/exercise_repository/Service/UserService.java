package com.udemycourse.springboot.exercise_repository.Service;


import com.udemycourse.springboot.exercise_repository.Api.ApiException;
import com.udemycourse.springboot.exercise_repository.Model.User;
import com.udemycourse.springboot.exercise_repository.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    // GET
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ADD
    public void addUser(User user) {
        userRepository.save(user);
    }

    // UPDATE
    public void updateUser(Integer id, User user) {
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null) {
            throw new ApiException("User not found");
        }
        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());
        userRepository.save(oldUser);
    }

    // DELETE
    public void deleteUser(Integer id) {

        User user = userRepository.findUserById(id);

        if (user == null) {
            throw new ApiException("User not found");
        }

        userRepository.delete(user);
    }

    // Check username and password
    public User checkUser(String username, String password) {

        User user = userRepository.findUserByUsernameAndPassword(username, password);

        if (user == null) {
            throw new ApiException("Username or password is incorrect");
        }

        return user;
    }

    // Get user by email
    public User getUserByEmail(String email) {

        User user = userRepository.findUserByEmail(email);

        if (user == null) {
            throw new ApiException("User not found");
        }

        return user;
    }

    // Get all users with specific role
    public List<User> getUsersByRole(String role) {

        List<User> users = userRepository.findUsersByRole(role);

        if (users.isEmpty()) {
            throw new ApiException("No users found");
        }

        return users;
    }

    // Get all users with specific age or above
    public List<User> getUsersByAge(Integer age) {

        List<User> users = userRepository.findUsersByAgeGreaterThanEqual(age);

        if (users.isEmpty()) {
            throw new ApiException("No users found");
        }

        return users;
    }

}
