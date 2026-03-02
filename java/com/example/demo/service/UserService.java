package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public List<User> findAll() {
        return userMapper.findAll();
    }

    public User findById(String id) {
        return userMapper.findById(id);
    }
    public int addUser(User user){
        userMapper.insert(user);
        return 0;
    }
    public int deleteUser(Integer id){
        userMapper.deleteById(id);
        return 0;
    }
    public int updateUser(User user){
        userMapper.update(user);
        return 0;
    }
}
