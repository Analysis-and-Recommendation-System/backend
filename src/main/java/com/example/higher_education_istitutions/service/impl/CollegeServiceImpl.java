package com.example.higher_education_istitutions.service.impl;

import com.example.higher_education_istitutions.mapper.highschool.CollegeMapper;
import com.example.higher_education_istitutions.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class CollegeServiceImpl implements CollegeService {

    @Autowired
    private CollegeMapper collegeMapper;

    @Override
    public List<Map<String, Object>> queryColleges(String province, String examineeType, Integer score) {
        // 参数校验
        if (province == null || province.trim().isEmpty()) {
            throw new IllegalArgumentException("省份不能为空");
        }
        if (examineeType == null || examineeType.trim().isEmpty()) {
            throw new IllegalArgumentException("考生类别不能为空");
        }
        if (score == null) {
            throw new IllegalArgumentException("分数不能为空");
        }
        if (score < 0) {
            throw new IllegalArgumentException("分数不能为负数");
        }

        return collegeMapper.queryColleges(province, examineeType, score);
    }

    @Override
    public List<Map<String, Object>> queryByCollegeName(String collegeName) {
        if (collegeName == null || collegeName.trim().isEmpty()) {
            throw new IllegalArgumentException("院校名称不能为空");
        }
        return collegeMapper.queryByCollegeName(collegeName.trim());
    }

    @Override
    public List<Map<String, Object>> queryByMinScore(Integer score) {
        if (score == null) {
            throw new IllegalArgumentException("分数不能为空");
        }
        if (score < 0) {
            throw new IllegalArgumentException("分数不能为负数");
        }
        return collegeMapper.queryByMinScore(score);
    }

    @Override
    public List<Map<String, Object>> queryByBatch(String batch) {
        if (batch == null || batch.trim().isEmpty()) {
            throw new IllegalArgumentException("录取批次不能为空");
        }
        return collegeMapper.queryByBatch(batch.trim());
    }

    @Override
    public List<Map<String, Object>> queryByExamineeTypeOnly(String examineeType) {
        if (examineeType == null || examineeType.trim().isEmpty()) {
            throw new IllegalArgumentException("考生类别不能为空");
        }
        return collegeMapper.queryByExamineeTypeOnly(examineeType.trim());
    }

    @Override
    public List<Map<String, Object>> queryByMultipleConditions(String collegeName, String batch,
                                                               String examineeType, Integer minScore,
                                                               Integer maxScore) {
        // 至少需要一个查询条件
        if ((collegeName == null || collegeName.trim().isEmpty()) &&
                (batch == null || batch.trim().isEmpty()) &&
                (examineeType == null || examineeType.trim().isEmpty()) &&
                minScore == null && maxScore == null) {
            throw new IllegalArgumentException("至少需要一个查询条件");
        }

        // 验证分数
        if (minScore != null && minScore < 0) {
            throw new IllegalArgumentException("最低分不能为负数");
        }
        if (maxScore != null && maxScore < 0) {
            throw new IllegalArgumentException("最高分不能为负数");
        }
        if (minScore != null && maxScore != null && minScore > maxScore) {
            throw new IllegalArgumentException("最低分不能高于最高分");
        }

        return collegeMapper.queryByMultipleConditions(
                collegeName != null ? collegeName.trim() : null,
                batch != null ? batch.trim() : null,
                examineeType != null ? examineeType.trim() : null,
                minScore, maxScore
        );
    }
}