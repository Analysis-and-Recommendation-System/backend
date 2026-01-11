package com.example.higher_education_istitutions.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Objects;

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
    // 无参构造函数（重要！解决JSON序列化问题）
    public College() {
    }

    // 全参构造函数（可选）
    public College(Integer id, String province, String examineeType, Integer admissionYear,
                   String admissionBatch, Integer minScore, String schoolName, String remark) {
        this.id = id;
        this.province = province;
        this.examineeType = examineeType;
        this.admissionYear = admissionYear;
        this.admissionBatch = admissionBatch;
        this.minScore = minScore;
        this.schoolName = schoolName;
        this.remark = remark;
    }

    // Getter 和 Setter 方法

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getExamineeType() {
        return examineeType;
    }

    public void setExamineeType(String examineeType) {
        this.examineeType = examineeType;
    }

    public Integer getAdmissionYear() {
        return admissionYear;
    }

    public void setAdmissionYear(Integer admissionYear) {
        this.admissionYear = admissionYear;
    }

    public String getAdmissionBatch() {
        return admissionBatch;
    }

    public void setAdmissionBatch(String admissionBatch) {
        this.admissionBatch = admissionBatch;
    }

    public Integer getMinScore() {
        return minScore;
    }

    public void setMinScore(Integer minScore) {
        this.minScore = minScore;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    // 可选：重写toString方法便于调试
    @Override
    public String toString() {
        return "College{" +
                "id=" + id +
                ", province='" + province + '\'' +
                ", examineeType='" + examineeType + '\'' +
                ", admissionYear=" + admissionYear +
                ", admissionBatch='" + admissionBatch + '\'' +
                ", minScore=" + minScore +
                ", schoolName='" + schoolName + '\'' +
                ", remark='" + remark + '\'' +
                '}';
    }

    // 可选：重写equals和hashCode方法
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        College college = (College) o;
        return Objects.equals(id, college.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
