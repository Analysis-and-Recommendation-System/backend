package com.example.higher_education_istitutions.mapper.highschool;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

@Mapper
public interface CollegeMapper {

    // 1. 原始方法：根据省份、考生类别和分数查询院校
    @Select("SELECT `院校名称`, `录取批次`, `最低分`, `省份`, `考生类别` " +
            "FROM yunnan_college_admission_2023 " +
            "WHERE `省份` = #{province} " +
            "AND `考生类别` = #{examineeType} " +
            "AND `最低分` <= #{score} " +
            "ORDER BY `最低分` DESC")
    List<Map<String, Object>> queryColleges(
            @Param("province") String province,
            @Param("examineeType") String examineeType,
            @Param("score") Integer score
    );

    // 2. 根据院校名称模糊查询
    @Select("SELECT `院校名称`, `录取批次`, `最低分`, `省份`, `考生类别` " +
            "FROM yunnan_college_admission_2023 " +
            "WHERE `院校名称` LIKE CONCAT('%', #{collegeName}, '%') " +
            "ORDER BY `最低分` DESC")
    List<Map<String, Object>> queryByCollegeName(
            @Param("collegeName") String collegeName
    );

    // 3. 根据最低分查询（大于等于指定分数）
    @Select("SELECT `院校名称`, `录取批次`, `最低分`, `省份`, `考生类别` " +
            "FROM yunnan_college_admission_2023 " +
            "WHERE `最低分` >= #{score} " +
            "ORDER BY `最低分` ASC")
    List<Map<String, Object>> queryByMinScore(
            @Param("score") Integer score
    );

    // 4. 根据录取批次查询
    @Select("SELECT `院校名称`, `录取批次`, `最低分`, `省份`, `考生类别` " +
            "FROM yunnan_college_admission_2023 " +
            "WHERE `录取批次` = #{batch} " +
            "ORDER BY `最低分` DESC")
    List<Map<String, Object>> queryByBatch(
            @Param("batch") String batch
    );

    // 5. 根据考生类别查询
    @Select("SELECT `院校名称`, `录取批次`, `最低分`, `省份` " +
            "FROM yunnan_college_admission_2023 " +
            "WHERE `考生类别` = #{examineeType} " +
            "ORDER BY `最低分` DESC")
    List<Map<String, Object>> queryByExamineeTypeOnly(
            @Param("examineeType") String examineeType
    );

    // 6. 组合条件查询（可选条件）
    @Select("<script>" +
            "SELECT `院校名称`, `录取批次`, `最低分`, `省份`, `考生类别` " +
            "FROM yunnan_college_admission_2023 " +
            "WHERE 1=1 " +
            "<if test='collegeName != null and collegeName != \"\"'> " +
            "   AND `院校名称` LIKE CONCAT('%', #{collegeName}, '%') " +
            "</if> " +
            "<if test='batch != null and batch != \"\"'> " +
            "   AND `录取批次` = #{batch} " +
            "</if> " +
            "<if test='examineeType != null and examineeType != \"\"'> " +
            "   AND `考生类别` = #{examineeType} " +
            "</if> " +
            "<if test='minScore != null'> " +
            "   AND `最低分` >= #{minScore} " +
            "</if> " +
            "<if test='maxScore != null'> " +
            "   AND `最低分` &lt;= #{maxScore} " +
            "</if> " +
            "ORDER BY `最低分` DESC " +
            "</script>")
    List<Map<String, Object>> queryByMultipleConditions(
            @Param("collegeName") String collegeName,
            @Param("batch") String batch,
            @Param("examineeType") String examineeType,
            @Param("minScore") Integer minScore,
            @Param("maxScore") Integer maxScore
    );
}