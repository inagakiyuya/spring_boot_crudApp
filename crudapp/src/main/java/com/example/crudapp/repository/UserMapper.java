package com.example.crudapp.repository;

import org.apache.ibatis.annotations.Mapper;

import com.example.crudapp.domain.user.model.MUser;

@Mapper
public interface UserMapper {
    
    /** ユーザー登録 */
    public int insertOne(MUser user);
}
