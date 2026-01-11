package com.example.higher_education_istitutions.mapper.user;

import com.example.higher_education_istitutions.entity.Admin;

import com.example.higher_education_istitutions.entity.College;
import com.example.higher_education_istitutions.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface AdminMapper {

    //查询所有用户
    @Select("select * from user ")
    List<User> findAllusers();
    @Select("select * from admin where adminname=#{adminname}")
    Admin findAdminName(String username);

    @Select("select * from admin where id =#{id}")
    Admin findByAdminId(String username);
    @Select("select * from user where username =#{username}")
    List<User> findByUserName(String username);
    //更新
    @Update("update admin set nickname = #{nickname},email = #{email},update_time = #{updateTime} where id = #{id}")
    void update(Admin admin);

    @Update("update admin set user_pic = #{avatarUrl},update_time =now() where id = #{id}")
    void updateAdminAvatar(String avatarUrl,Integer id);

    @Update("update admin set password = #{md5String},update_time =now() where id = #{id}")
    void updateAdminPwd(String md5String, Integer id);


    @Select("select * from user where id=#{id}")
    List<User> findUserId();

    @Select("select * from user where nickname = #{nickname}")
    List<User> findByNickName(String nickname);


    @Insert("insert into user(username, password, nickname, email, create_time, update_time, role)"+"values(#{username},#{password},#{nickname},#{email},now(),now(),0)")
    void add(String username, String password, String nickname, String email);

    @Delete("delete from user where username =#{username}")
    void delete(String username);

    @Update("update user set password = #{password},update_time = now() where username = #{username}")
    void updateUser(String username,String password);


    @Select("SELECT `院校名称`, `录取批次`, `最低分`, `省份`, `考生类别` " +
            "FROM highschool.yunnan_college_admission_2023 ")
    List<Map<String, Object>> listColleges();

    @Insert("insert into highschool.yunnan_college_admission_2023(`院校名称`,`录取批次`,`考生类别`,`最低分`,`招生年份`,`院校代码`,`最低分位次`,`最低分线差`,`批次线`,`备注`,`省份`)"+"values(#{collegeName},#{batch},#{examineeType},#{minScore},#{year},#{institution_code},#{minRank},#{minScoreDifference},#{batchLine},#{remark},#{province})")
    void addColleges(String collegeName, String batch, String examineeType, Integer minScore, Integer year, String institution_code, Integer minRank, Integer minScoreDifference, Integer batchLine, String remark,String province);

    @Delete("delete from highschool.yunnan_college_admission_2023 where `院校代码` =#{institution_code}")
    void deleteCollegeData(String institution_code);

    @Update("update highschool.yunnan_college_admission_2023 set `院校名称` = #{collegeName},`录取批次` = #{batch}, `考生类别` = #{examineeType},`最低分` = #{minScore},`招生年份` = #{year} ,`最低分位次` = #{minRank},`最低分线差`= #{minScoreDifference},`批次线` = #{batchLine},`备注`=#{remark},`省份` = #{province} where `院校代码` = #{institution_code}")
    void updateCollegeData(String collegeName, String batch, String examineeType, Integer minScore, Integer year, String institution_code, Integer minRank, Integer minScoreDifference, Integer batchLine, String remark,String province);
}
