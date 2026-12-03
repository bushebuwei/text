package com.customer.text.controller;

import com.customer.text.entity.User;  // ✅ 你自己的实体类
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("db")
public class DbController {
    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Autowired
    private UserService userService;


    @GetMapping("test")
    public String testConn(){
        Long count = jdbcTemplate.queryForObject("select count(*) from `user`", Long.class);
        List<User> users = userService.getAllUser();
        for(User user:users){
            Integer id=user.getId();
            System.out.println(id);
        }
        return "数据库连接成功，user表总数：" + count;
    }
}
