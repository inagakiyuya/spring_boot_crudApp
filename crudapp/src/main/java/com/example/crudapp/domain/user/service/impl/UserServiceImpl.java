package com.example.crudapp.domain.user.service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.crudapp.domain.user.model.MUser;
import com.example.crudapp.domain.user.service.UserService;
import com.example.crudapp.repository.UserMapper;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper mapper;

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl (UserMapper mapper, PasswordEncoder passwordEncoder) {
        this.mapper = mapper;
        this.passwordEncoder = passwordEncoder;
    }

    /** ユーザー登録(1件) */
    @Override
    public void signup(MUser user) {
        user.setDepartmentId(1);
        user.setRole("ROLE_GENERAL");

        // パスワード暗号化
        String rawPassword = user.getPassword();
        user.setPassword(rawPassword);

        mapper.insertOne(user);
    }

    /** ユーザー検索(複数) */
    @Override
    public List<MUser> selectUsers(MUser user) {
        return mapper.findMany(user);
    }

    /** ユーザー検索(1件) */
    @Override
    public MUser selectUser(String userId) {
        return mapper.findUser(userId);
    }

    /** ユーザー更新(1件) */
    @Transactional
    @Override
    public void updateUserInfo(MUser user) {
        mapper.updateUser(user);

        // 例外を発生させる
        // int i = 1/0;
    }

    /** ユーザー削除(1件) */
    @Override
    public void deleteUserInfo(MUser user) {
        int count = mapper.deleteUser(user);
    }

    /** ユーザー検索(1件) */
    @Override
    public MUser selectLoginUser(String userId) {
        return mapper.findLoginUser(userId);
    }
}
