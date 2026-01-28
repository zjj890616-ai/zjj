package com.example.multids.service;

import com.example.multids.entity.User;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserQueryService {

    private final com.example.multids.mapper.primary.UserMapper primaryUserMapper;
    private final com.example.multids.mapper.secondary.UserMapper secondaryUserMapper;

    public UserQueryService(
            com.example.multids.mapper.primary.UserMapper primaryUserMapper,
            com.example.multids.mapper.secondary.UserMapper secondaryUserMapper) {
        this.primaryUserMapper = primaryUserMapper;
        this.secondaryUserMapper = secondaryUserMapper;
    }

    public List<User> listFromPrimary() {
        return primaryUserMapper.selectList(null);
    }

    public List<User> listFromSecondary() {
        return secondaryUserMapper.selectList(null);
    }
}
