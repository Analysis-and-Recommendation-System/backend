package com.example.higher_education_istitutions.mapper.user;

import com.example.higher_education_istitutions.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper {
    @Select("select * from user where username=#{username}")
    User findByUserName(String username);

    @Select("select * from user where id =#{id}")
    User findByUserId(String username);
    @Insert("insert into  user(username,password,nickname,email,create_time,update_time,role)"+
            " values(#{username},#{password},#{nickname},#{email},now(),now(),0)")
    void add(String username, String password, String nickname, String email);

    //更新
    @Update("update user set nickname = #{nickname},email = #{email},update_time = #{updateTime} where id = #{id}")
    void update(User user);

    @Update("update user set user_pic = #{avatarUrl},update_time =now() where id = #{id}")
    void updateAvatar(String avatarUrl,Integer id);

    @Update("update user set password = #{md5String},update_time =now() where id = #{id}")
    void updatePwd(String md5String, Integer id);
}
