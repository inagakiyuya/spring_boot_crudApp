package com.example.crudapp.domain.user.service;

import java.util.List;

import com.example.crudapp.domain.user.model.MUser;

public interface UserService {
    /** ユーザー登録 */
    public void signup(MUser user);

    /** ユーザー検索(複数) */
    public List<MUser> selectUsers(MUser user);

    /** ユーザー検索 */
    public MUser selectUser(String userId);

    /** ユーザー更新 */
    public void updateUserInfo(MUser user);

    /** ユーザー削除 */
    public void deleteUserInfo(MUser user);

    /** ログインユーザー検索 */
    public MUser selectLoginUser(String userId);
}
