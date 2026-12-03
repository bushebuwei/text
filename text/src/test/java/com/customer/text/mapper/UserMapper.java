package com.customer.text.mapper;

import com.customer.text.entity.User;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface UserMapper {
    List<User> selectAll();
}
