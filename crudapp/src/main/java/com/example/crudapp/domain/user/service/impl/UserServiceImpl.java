package com.example.crudapp.domain.user.service.impl;

import org.springframework.stereotype.Service;

import com.example.crudapp.domain.user.model.MUser;
import com.example.crudapp.domain.user.service.UserService;
import com.example.crudapp.repository.UserMapper;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper mapper;

    public UserServiceImpl (UserMapper mapper) {
        this.mapper = mapper;
    }

    /** ユーザー登録 */
    @Override
    public void signup(MUser user) {
        user.setDepartmentId(1);
        user.setRole("ROLE_GENERAL");
        mapper.insertOne(user);
    }
}
