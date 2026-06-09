package com.example.donation.mapper;

import com.example.donation.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO user(username, password, nickname, email, phone, avatar, status) " +
            "VALUES(#{username}, #{password}, #{nickname}, #{email}, #{phone}, #{avatar}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);

    @Update("UPDATE user SET nickname = #{nickname}, email = #{email}, phone = #{phone}, " +
            "avatar = #{avatar}, status = #{status} WHERE id = #{id}")
    int update(User user);

    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Long id);

    @Select("SELECT * FROM user")
    List<User> selectAll();
}
