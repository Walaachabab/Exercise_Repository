package com.udemycourse.springboot.exercise_repository.Controller;


import com.udemycourse.springboot.exercise_repository.Api.ApiResponse;
import com.udemycourse.springboot.exercise_repository.Model.User;
import com.udemycourse.springboot.exercise_repository.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // GET
    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    // ADD
    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user,
                                     Errors errors) {

        if (errors.hasErrors()) {
            String message =
                    errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        userService.addUser(user);

        return ResponseEntity.status(200)
                .body(new ApiResponse("User added successfully"));
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,
                                        @RequestBody @Valid User user,
                                        Errors errors) {

        if (errors.hasErrors()) {

            String message =
                    errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        userService.updateUser(id, user);

        return ResponseEntity.status(200)
                .body(new ApiResponse("User updated successfully"));
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {

        userService.deleteUser(id);

        return ResponseEntity.status(200)
                .body(new ApiResponse("User deleted successfully"));
    }


    // Check username and password
    @GetMapping("/check/{username}/{password}")
    public ResponseEntity<?> checkUser(@PathVariable String username,
                                       @PathVariable String password) {

        return ResponseEntity.status(200)
                .body(userService.checkUser(username, password));
    }


    // Get user by email
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {

        return ResponseEntity.status(200)
                .body(userService.getUserByEmail(email));
    }


    // Get all users with specific role
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {

        return ResponseEntity.status(200)
                .body(userService.getUsersByRole(role));
    }


    // Get all users with specific age or above
    @GetMapping("/age/{age}")
    public ResponseEntity<?> getUsersByAge(@PathVariable Integer age) {

        return ResponseEntity.status(200)
                .body(userService.getUsersByAge(age));
    }


}