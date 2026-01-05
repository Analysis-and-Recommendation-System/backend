package com.example.higher_education_istitutions;

import com.example.higher_education_istitutions.service.CollegeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.List;
import java.util.Map;

@SpringBootTest
public class CollegeTest {

    @Autowired
    private CollegeService collegeService;

    @Autowired(required = false)
    @Qualifier("highschoolDataSource")  // 注入高校数据源
    private DataSource highschoolDataSource;

    @Test
    public void testDatabaseConnection() {
        try {
            // 测试高校数据库连接
            Connection conn = highschoolDataSource.getConnection();
            System.out.println("高校数据库连接成功: " + conn.getMetaData().getURL());

            // 查询表结构
            ResultSet tables = conn.getMetaData().getTables(null, null, "yunnan_college_admission_2023", null);
            if (tables.next()) {
                System.out.println("表 yunnan_college_admission_2023 存在");
            } else {
                System.out.println("表 yunnan_college_admission_2023 不存在");
            }

            // 查询表中数据量
            String countSql = "SELECT COUNT(*) as count FROM yunnan_college_admission_2023";
            JdbcTemplate jdbcTemplate = new JdbcTemplate(highschoolDataSource);
            Integer count = jdbcTemplate.queryForObject(countSql, Integer.class);
            System.out.println("高校表数据量: " + count);

            conn.close();
        } catch (Exception e) {
            System.err.println("高校数据库连接失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void testQueryColleges() {
        System.out.println("=== 开始测试高校查询 ===");

        // 测试参数
        String province = "云南";
        String examineeType = "理科";
        Integer score = 500;

        try {
            // 调用查询方法
            List<Map<String, Object>> result = collegeService.queryColleges(province, examineeType, score);

            // 打印结果
            System.out.println("查询到 " + result.size() + " 条记录:");
            for (Map<String, Object> row : result) {
                System.out.println("学校: " + row.get("院校名称") +
                        ", 批次: " + row.get("录取批次"));
            }

            // 如果没有数据，可能是条件太严格或数据不存在
            if (result.isEmpty()) {
                System.out.println("没有查询到数据，可能的原因:");
                System.out.println("1. 数据库中无匹配数据");
                System.out.println("2. SQL条件太严格");
                System.out.println("3. 表名或字段名不正确");
            }

        } catch (Exception e) {
            System.err.println("查询失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void testSimpleQuery() {
        System.out.println("=== 开始简单查询测试 ===");

        try {
            // 先执行一个简单的查询测试
            JdbcTemplate jdbcTemplate = new JdbcTemplate(highschoolDataSource);

            // 测试1：使用正确的汉字列名
            String sql = "SELECT `省份`, `考生类别`, COUNT(*) as count " +
                    "FROM yunnan_college_admission_2023 " +
                    "GROUP BY `省份`, `考生类别`";

            System.out.println("执行的SQL: " + sql);

            List<Map<String, Object>> result = jdbcTemplate.queryForList(sql);

            if (result.isEmpty()) {
                System.out.println("查询结果为空");
            } else {
                System.out.println("查询成功！共找到 " + result.size() + " 条记录");
                System.out.println("简单查询结果:");

                // 只显示前5条记录，避免输出太多
                int limit = Math.min(result.size(), 5);
                for (int i = 0; i < limit; i++) {
                    Map<String, Object> row = result.get(i);
                    System.out.println((i+1) + ". 省份: " + row.get("省份") +
                            ", 考生类别: " + row.get("考生类别") +
                            ", 数量: " + row.get("count"));
                }

                if (result.size() > 5) {
                    System.out.println("... 还有 " + (result.size() - 5) + " 条记录未显示");
                }
            }

        } catch (Exception e) {
            System.err.println("简单查询失败: " + e.getMessage());
            e.printStackTrace();

        }
    }


}

