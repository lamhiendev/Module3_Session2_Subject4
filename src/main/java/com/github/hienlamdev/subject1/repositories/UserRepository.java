package com.github.hienlamdev.subject1.repositories;

import com.github.hienlamdev.subject1.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class UserRepository {
    List<User> users = new ArrayList<>(List.of(
            new User(1L,"hienlamdev","hienlamdev@gmail.com","developer"),
            new User(2L,"giahan","giahan@gmail.com","customer"),
            new User(3L,"baongan","ngannguyen@gmail.com","PM")
    ));

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
