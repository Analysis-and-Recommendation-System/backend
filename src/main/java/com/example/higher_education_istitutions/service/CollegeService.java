package com.example.higher_education_istitutions.service;

import java.util.List;
import java.util.Map;

public interface CollegeService {

    // 1. 原始查询方法
    List<Map<String, Object>> queryColleges(String province, String examineeType, Integer score);

    // 2. 根据院校名称查询
    List<Map<String, Object>> queryByCollegeName(String collegeName);

    // 3. 根据最低分查询
    List<Map<String, Object>> queryByMinScore(Integer score);

    // 4. 根据录取批次查询
    List<Map<String, Object>> queryByBatch(String batch);

    // 5. 根据考生类别查询
    List<Map<String, Object>> queryByExamineeTypeOnly(String examineeType);

    // 6. 组合条件查询
    List<Map<String, Object>> queryByMultipleConditions(String collegeName, String batch,
                                                        String examineeType, Integer minScore,
                                                        Integer maxScore);
}