package com.example.multids.mapper.primary;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.multids.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
