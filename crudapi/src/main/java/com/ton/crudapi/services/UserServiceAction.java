package com.ton.crudapi.services;

import com.ton.crudapi.entity.User;
import com.ton.crudapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceAction implements UserService {

    private UserRepository userRepository;

    @Autowired
    public UserServiceAction(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findId(Integer Id) {
        Optional<User> result = userRepository.findById(Id);
        User data = null;

        if (result.isPresent()){
            data = result.get();
        }else {
            throw new RuntimeException("ไม่พบข้อมูล"+Id);
        }
        return data;
    }

    @Override
    public String deleteById(Integer Id) {
         userRepository.deleteById(Id);
        return "";
    }


}
