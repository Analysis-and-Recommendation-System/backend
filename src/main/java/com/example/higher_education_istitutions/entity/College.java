package com.example.higher_education_istitutions.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data // 用Lombok简化get/set
public class College {
    private Integer id;//编号
    private String province; // 省份
    private String examineeType; // 考生类别
    private Integer admissionYear; // 招生年份
    private String admissionBatch; // 录取批次
    private Integer minScore; // 最低分批次线
    private String schoolName; // 学校名称
    private String remark;
}
