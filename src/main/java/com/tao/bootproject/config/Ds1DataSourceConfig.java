package com.tao.bootproject.config;


import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceBuilder;
import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.config.GlobalConfig;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import javax.sql.DataSource;

@Configuration
@MapperScan(basePackages={"com.tao.**.dao"},sqlSessionFactoryRef = "sqlSessionFactory-mysql")
public class Ds1DataSourceConfig {

    @Bean(name = "transactionManager-mysql")
    @Primary
    public DataSourceTransactionManager transactionManager(@Qualifier("mysql") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name="mysql")
    @ConfigurationProperties("spring.datasource.druid.mysql")
    public DataSource dataSourceJdbc(){
        return DruidDataSourceBuilder.create().build();
    }

    @Primary
    @Bean(name={"sqlSessionFactory-mysql"})
    public SqlSessionFactory sqlSessionFactroy(@Qualifier("mysql") DataSource dataSource) throws Exception{
        GlobalConfig gcfg = new GlobalConfig();
//        gcfg.setDbConfig(new GlobalConfig.DbConfig().setDbType(DbType.MYSQL));
        gcfg.setDbConfig(new GlobalConfig.DbConfig());
        MybatisConfiguration mcfg = new MybatisConfiguration();
        mcfg.setJdbcTypeForNull(JdbcType.NULL);

        final MybatisSqlSessionFactoryBean factoryBean=new MybatisSqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
//        factoryBean.setPlugins(new Interceptor[]{new PaginationInterceptor()});
        factoryBean.setGlobalConfig(gcfg);
        factoryBean.setConfiguration(mcfg);
        return factoryBean.getObject();
    }

    @Bean("batchSqlSessionTemplate")
    public SqlSessionTemplate setSqlSessionTemplate(@Qualifier("sqlSessionFactory-mysql")SqlSessionFactory sqlSessionFactory){
        return new SqlSessionTemplate(sqlSessionFactory, ExecutorType.BATCH);
    }



}
