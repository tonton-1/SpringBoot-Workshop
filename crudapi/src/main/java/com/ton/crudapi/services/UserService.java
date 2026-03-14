package com.ton.crudapi.services;

import com.ton.crudapi.entity.User;

import java.util.List;

public interface UserService {

    User save(User user);
    List<User> findAll();
    User findId(Integer Id);
    String deleteById(Integer Id);
}
