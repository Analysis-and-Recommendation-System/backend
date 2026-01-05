package com.example.higher_education_istitutions.config;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import javax.sql.DataSource;

@Configuration
@MapperScan(
        basePackages = "com.example.higher_education_istitutions.mapper.highschool",
        sqlSessionFactoryRef = "highschoolSqlSessionFactory"
)
public class HighschoolDataSourceConfig {

    @Bean(name = "highschoolDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.highschool")
    public DataSource highschoolDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "highschoolSqlSessionFactory")
    public SqlSessionFactory highschoolSqlSessionFactory(
            @Qualifier("highschoolDataSource") DataSource dataSource) throws Exception {
        MybatisSqlSessionFactoryBean factoryBean = new MybatisSqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);

        // 配置实体类包路径
        factoryBean.setTypeAliasesPackage("com.example.higher_education_istitutions.entity");

        // 配置Mapper XML文件位置
//        factoryBean.setMapperLocations(
//                new PathMatchingResourcePatternResolver()
//                        .getResources("classpath:mapper/highschool/*.xml")
//        );

        MybatisConfiguration configuration = new MybatisConfiguration();
        configuration.setMapUnderscoreToCamelCase(true);
        configuration.setLogImpl(org.apache.ibatis.logging.stdout.StdOutImpl.class);
        factoryBean.setConfiguration(configuration);

        return factoryBean.getObject();
    }

    @Bean(name = "highschoolTransactionManager")
    public DataSourceTransactionManager highschoolTransactionManager(
            @Qualifier("highschoolDataSource") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = "highschoolSqlSessionTemplate")
    public SqlSessionTemplate highschoolSqlSessionTemplate(
            @Qualifier("highschoolSqlSessionFactory") SqlSessionFactory sqlSessionFactory) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}