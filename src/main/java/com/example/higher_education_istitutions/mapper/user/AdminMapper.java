package com.example.higher_education_istitutions.mapper.user;

import com.example.higher_education_istitutions.entity.Admin;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
@Mapper
public interface AdminMapper {
    @Select("select * from admin where adminname=#{adminname}")
    Admin findAdminName(String username);

    @Select("select * from admin where id =#{id}")
    Admin findByAdminId(String username);

    //更新
    @Update("update admin set nickname = #{nickname},email = #{email},update_time = #{updateTime} where id = #{id}")
    void update(Admin admin);

    @Update("update admin set user_pic = #{avatarUrl},update_time =now() where id = #{id}")
    void updateAdminAvatar(String avatarUrl,Integer id);

    @Update("update admin set password = #{md5String},update_time =now() where id = #{id}")
    void updateAdminPwd(String md5String, Integer id);
}
