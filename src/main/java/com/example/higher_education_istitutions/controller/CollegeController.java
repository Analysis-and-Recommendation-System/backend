package com.example.higher_education_istitutions.controller;

import com.example.higher_education_istitutions.service.CollegeService;
import com.example.higher_education_istitutions.entity.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    // 1. 原始查询：根据省份、考生类别和分数查询
    @GetMapping("/query")
    public Result queryColleges(
            @RequestParam String province,
            @RequestParam String examineeType,
            @RequestParam Integer score) {
        try {
            List<Map<String, Object>> colleges = collegeService.queryColleges(province, examineeType, score);
            return Result.success("查询成功", colleges);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // 2. 根据院校名称查询
    @GetMapping("/byName")
    public Result queryByCollegeName(
            @RequestParam String collegeName) {
        try {
            List<Map<String, Object>> result = collegeService.queryByCollegeName(collegeName);
            return Result.success("查询成功", result);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // 3. 根据最低分查询
    @GetMapping("/byMinScore")
    public Result queryByMinScore(
            @RequestParam Integer score) {
        try {
            List<Map<String, Object>> result = collegeService.queryByMinScore(score);
            return Result.success("查询成功", result);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // 4. 根据录取批次查询
    @GetMapping("/byBatch")
    public Result queryByBatch(
            @RequestParam String batch) {
        try {
            List<Map<String, Object>> result = collegeService.queryByBatch(batch);
            return Result.success("查询成功", result);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // 5. 根据考生类别查询
    @GetMapping("/byExamineeType")
    public Result queryByExamineeTypeOnly(
            @RequestParam String examineeType) {
        try {
            List<Map<String, Object>> result = collegeService.queryByExamineeTypeOnly(examineeType);
            return Result.success("查询成功", result);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // 6. 组合条件查询
    @GetMapping("/advanced")
    public Result queryByMultipleConditions(
            @RequestParam(required = false) String collegeName,
            @RequestParam(required = false) String batch,
            @RequestParam(required = false) String examineeType,
            @RequestParam(required = false) Integer minScore,
            @RequestParam(required = false) Integer maxScore) {
        try {
            List<Map<String, Object>> result = collegeService.queryByMultipleConditions(
                    collegeName, batch, examineeType, minScore, maxScore
            );
            return Result.success("查询成功", result);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    // 健康检查接口
    @GetMapping("/health")
    public Result healthCheck() {
        return Result.success("高校查询服务运行正常", null);
    }
}