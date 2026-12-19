package com.example.crudapp.domain.user.service;

import com.example.crudapp.domain.user.model.MUser;

public interface UserService {
    /** ユーザー登録 */
    public void signup(MUser user);
}
