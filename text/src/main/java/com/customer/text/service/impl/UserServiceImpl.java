package com.customer.text.service.impl;

import com.customer.text.entity.User;
import com.customer.text.mapper.UserMapper;
import com.customer.text.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    // Service调用Mapper
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> getAllUsers() {
        // 调用mapper方法，mapper去执行xml里的sql
        return userMapper.selectAll();
    }

    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }
}
