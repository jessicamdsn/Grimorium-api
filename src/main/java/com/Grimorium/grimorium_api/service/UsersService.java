package com.Grimorium.grimorium_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Grimorium.grimorium_api.entity.Users;
import com.Grimorium.grimorium_api.repository.UsersRepository;

@Service
public class UsersService {
    @Autowired
    private UsersRepository usersRepository;

    public Users creteNewUser(Users newUsers){
        Users user = new Users();
        user.setName(newUsers.getName());
        user.setEmail(newUsers.getEmail());
        user.setPassword(newUsers.getPassword());
        return usersRepository.save(user);

        
    }
}
