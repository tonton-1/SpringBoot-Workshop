package com.ton.crudapi.controller;

import com.ton.crudapi.entity.User;
import com.ton.crudapi.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public User addUser(@RequestBody User user){
        user.setId(0);
        return userService.save(user);
    }

    @GetMapping("/users")
    public List<User> getAllUser(){
        return userService.findAll();
    }


    @GetMapping("/users/{id}")
    public User findId(@PathVariable int id){
    User myUser = userService.findId(id);
    if (myUser == null){
        throw new RuntimeException("ไม่พบ"+id);
    }
    return myUser;
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id){
       User user = userService.findId(id);
       if (user==null){
           throw new RuntimeException("ไม่พบ ID"+id);
       }else{
           userService.deleteById(id);
       }
       return "ลบข้อมูลผู้ใช้รหัส"+id+"เรียบร้อย";
    }


    @PutMapping("/users")
    public User updateUser(@RequestBody User user){
        userService.findId(user.getId());


        return userService.save(user);
    }



}
