package com.example.crudapp.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.crudapp.domain.user.model.MUser;

@Mapper
public interface UserMapper {
    
    /** ユーザー登録 */
    public int insertOne(MUser user);

    /** ユーザー検索(複数) */
    public List<MUser> findMany(MUser user);

    /** ユーザー検索 */
    public MUser findUser(String userId);

    /** ユーザー更新(1件) */
    public void updateUser(@Param("user") MUser user);

    /** ユーザー削除(1件) */
    public int deleteUser(@Param("user") MUser user);

    /** ログインユーザー取得 */
    public MUser findLoginUser(String userId);
}
