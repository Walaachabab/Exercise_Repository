package com.udemycourse.springboot.exercise_repository.Repository;

import com.udemycourse.springboot.exercise_repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {


       User findUserById(Integer id);

       @Query("select u from User u where u.username=?1 and u.password=?2")
       User findUserByUsernameAndPassword(String username, String password);

       User findUserByEmail(String email);
       List<User> findUsersByRole(String role);

       @Query("select u from User u where u.age>=?1")
       List<User> findUsersByAgeGreaterThanEqual(Integer age);




}
