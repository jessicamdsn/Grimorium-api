package com.Grimorium.grimorium_api.service;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Grimorium.grimorium_api.entity.Users;
import com.Grimorium.grimorium_api.repository.UsersRepository;

@Service
public class UsersService {

    @Autowired
    private UsersRepository usersRepository;

    public Users creteNewUser(Users newUsers) {
        Users user = new Users();
        user.setName(newUsers.getName());
        user.setEmail(newUsers.getEmail());
        user.setPassword(newUsers.getPassword());
        return usersRepository.save(user);
    }

    public List<Users> getUsers() {
        List<Users> allUsers = usersRepository.findAll();
        return allUsers;
    }

    public Users getUser(int userId) {
        Optional<Users> user = usersRepository.findById(userId);
        if (user.isPresent()) {
            return user.get();
        }
        return null;
    }

    public Users updateUser(Users user) {
        Users userUpdate = getUser(user.getId());
        userUpdate.setName(user.getName());
        userUpdate.setEmail(user.getEmail());
        userUpdate.setPassword(user.getPassword());
        return usersRepository.save(userUpdate);
    }

    public void deleteUser(int userId) {
        usersRepository.deleteById(userId);
    }
}
