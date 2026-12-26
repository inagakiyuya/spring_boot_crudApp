package com.example.crudapp.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.crudapp.domain.user.model.MUser;

@Mapper
public interface UserMapper {
    
    /** ユーザー登録 */
    public int insertOne(MUser user);

    /** ユーザー検索(複数) */
    public List<MUser> findMany();

    /** ユーザー検索 */
    public MUser findUser(String userId);
}
