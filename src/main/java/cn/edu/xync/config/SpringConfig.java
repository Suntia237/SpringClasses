package cn.edu.xync.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.PropertySource;

/**
 * @Description:
 * @Author: GeMeng
 * @Date: 2026/11/16 14:37
 */
@Configuration
@ComponentScan("cn.edu.xync")
@PropertySource("classpath:jdbc.properties")
@Import({JdbcConfig.class, MybatisConfig.class})
public class SpringConfig {
}
