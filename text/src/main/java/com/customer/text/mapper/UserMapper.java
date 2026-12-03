package com.customer.text.mapper;

import com.customer.text.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    // 查询全部用户
    List<User> selectAll();
    // 根据id查询单个用户
    User selectById(Long id);
}
