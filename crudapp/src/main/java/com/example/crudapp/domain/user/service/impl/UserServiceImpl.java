package com.example.crudapp.domain.user.service.impl;

import java.util.List;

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

    /** ユーザー検索(複数) */
    @Override
    public List<MUser> selectUsers(MUser user) {
        return mapper.findMany(user);
    }

    /** ユーザー検索 */
    @Override
    public MUser selectUser(String userId) {
        return mapper.findUser(userId);
    }

    /** ユーザー更新 */
    @Override
    public void updateUserInfo(MUser user) {
        mapper.updateUser(user);
    }

    /** ユーザー削除 */
    @Override
    public void deleteUserInfo(MUser user) {
        int count = mapper.deleteUser(user);
    }
}
