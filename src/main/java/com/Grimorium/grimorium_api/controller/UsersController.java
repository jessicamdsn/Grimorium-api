package com.Grimorium.grimorium_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Grimorium.grimorium_api.entity.Users;
import com.Grimorium.grimorium_api.models.request.CreateUserDto;
import com.Grimorium.grimorium_api.models.response.CreateUserResponseDto;
import com.Grimorium.grimorium_api.models.response.MessageResponse;
import com.Grimorium.grimorium_api.service.UsersService;


@RestController
@RequestMapping("/users")
public class UsersController{

    @Autowired
    private UsersService usersService;

    @PostMapping("/create")
    public ResponseEntity<Object> createUser(@RequestBody CreateUserDto newUser ){
        Users user = usersService.creteNewUser(newUser);
        CreateUserResponseDto userResponse = new CreateUserResponseDto(user);
        return ResponseEntity.ok().body(userResponse);
    }

    @GetMapping("/all")
    public ResponseEntity<Object> getUsers(){
        List<Users> allUsers = usersService.getUsers();
        return ResponseEntity.ok().body(allUsers);
    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<Object> getUser(@PathVariable("userId") int userId){
        Users user = usersService.getUser(userId);
        return ResponseEntity.ok().body(user);
    }

    @PutMapping("/update")
    public ResponseEntity<Object> updateUser(@RequestBody Users userUpdate){
        Users user = usersService.updateUser(userUpdate);
        return ResponseEntity.ok().body(user);
    }

    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<Object> deleteUser(@PathVariable("userId") int userId){
        usersService.deleteUser(userId);
        return ResponseEntity.ok(new MessageResponse("Usuario excluido com sucesso!"));
    }
    
}